package com.ffmathy.pooparazzi.live

import android.os.Looper
import android.os.SystemClock
import android.view.InputDevice
import android.view.KeyCharacterMap
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ViewRootForTest
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getAllSemanticsNodes
import androidx.compose.ui.semantics.getOrNull
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.IdlingPolicies
import androidx.test.platform.app.InstrumentationRegistry
import com.ffmathy.pooparazzi.phone.MainActivity
import com.github.takahirom.roborazzi.ExperimentalRoborazziApi
import com.github.takahirom.roborazzi.captureScreenRoboImage
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.net.InetAddress
import java.net.ServerSocket
import java.net.SocketTimeoutException
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.TimeUnit
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.shadows.ShadowLooper

/**
 * The phone app, live: the real app (PooparazziApp and MainActivity) on Robolectric, as the app's tests run it, kept
 * running for a person or an agent to use through a window (scripts/ail/live/Viewer.java, started by
 * scripts/ail/run-live.sh). It is a test only to run on the test classpath: Gradle runs it when asked
 * (-Plive.phone, which scripts/ail/run-live.sh passes), never with the other tests.
 *
 * Each turn of its loop it lets the real time that went by pass on the phone (its clocks move with the wall clock),
 * carries out what the window sent, and, when the screen changed, writes it (every window, a sheet or dialog over the
 * app included) to screen.png in live.dir. The window sends one command per line on a local socket (live.port):
 * `down x y`, `move x y`, `up x y` (a finger, in the phone's pixels), `scroll x y dy` (a swipe of dy notches),
 * `back`, `key <KEYCODE name>`, `text <characters>`. Beside the screen it writes spoken.txt, what a screen reader
 * reads there ([writeSpoken]), which the window shows next to the phone. It stops when live.dir/stop appears.
 */
@OptIn(ExperimentalRoborazziApi::class)
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w390dp-h844dp-night-hdpi")
class LivePhone {
    private val dir = File(System.getProperty("live.dir").orEmpty())
    private val commands = ConcurrentLinkedQueue<String>()
    private var downTime = 0L

    @Test
    fun run() {
        assumeTrue("run by scripts/ail/run-live.sh", System.getProperty("live.dir").orEmpty().isNotBlank())
        dir.mkdirs()
        File(dir, "stop").delete()
        IdlingPolicies.setMasterPolicyTimeout(1, TimeUnit.DAYS)
        // Roborazzi writes images only while recording.
        System.setProperty("roborazzi.test.record", "true")
        val port = System.getProperty("live.port")?.toIntOrNull() ?: 47811
        ActivityScenario.launch(MainActivity::class.java).use {
            ServerSocket(port, 4, InetAddress.getLoopbackAddress()).use { server ->
                server.soTimeout = 1
                loop(server)
            }
        }
    }

    private fun loop(server: ServerSocket) {
        // Real time, which Robolectric leaves alone (it moves the phone's own clocks only as the looper idles).
        var last = System.nanoTime() / 1_000_000
        var lastShot = 0L
        var previous: ByteArray? = null
        var frames = 0
        while (!File(dir, "stop").exists()) {
            accept(server)
            var acted = false
            while (true) {
                val command = commands.poll() ?: break
                runCatching { act(command) }.onFailure { System.err.println("live: $command: $it") }
                acted = true
                idle(0)
            }
            val now = System.nanoTime() / 1_000_000
            idle(now - last)
            last = now
            // The screen, a few times a second, and at once after a command.
            if (acted || now - lastShot >= 250) {
                lastShot = now
                previous = shoot(previous)?.also { frames++ } ?: previous
                runCatching { writeSpoken() }.onFailure { System.err.println("live: screen reader: $it") }
            }
            Thread.sleep(15)
        }
        println("live: stopped after $frames frames")
    }

    /** Lets [millis] of the phone's time go by, and runs what is due. */
    private fun idle(millis: Long) {
        if (millis > 0) ShadowLooper.idleMainLooper(millis, TimeUnit.MILLISECONDS)
        shadowOf(Looper.getMainLooper()).idle()
    }

    /** Takes the next window that connects: its lines become commands. */
    private fun accept(server: ServerSocket) {
        val socket = try { server.accept() } catch (_: SocketTimeoutException) { return }
        Thread {
            socket.use { s ->
                BufferedReader(InputStreamReader(s.getInputStream(), Charsets.UTF_8)).lineSequence().forEach { commands.add(it) }
            }
        }.apply { isDaemon = true }.start()
    }

    /** Writes screen.png when it differs from [previous]; returns what it wrote, or null when nothing changed. */
    private fun shoot(previous: ByteArray?): ByteArray? {
        val next = File(dir, "screen.next.png")
        captureScreenRoboImage(next.path)
        val bytes = next.readBytes()
        if (previous != null && bytes.contentEquals(previous)) return null
        Files.move(next.toPath(), File(dir, "screen.png").toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE)
        return bytes
    }

    /**
     * What a screen reader (TalkBack) reads on the screen now, as spoken.txt in live.dir: one line per thing it stops
     * at, top to bottom, the way Compose merges a button with its text, with its role when it can be tapped. Every
     * window (a sheet or dialog over the app) is read, the one on top last.
     */
    private fun writeSpoken() {
        val lines = rootViews().flatMap { composeViews(it) }.flatMap { view ->
            view.semanticsOwner.getAllSemanticsNodes(mergingEnabled = true)
                .mapNotNull { node -> spoken(node)?.let { node.boundsInWindow to it } }
                .sortedWith(compareBy({ it.first.top.toInt() / 8 }, { it.first.left }))
                .map { it.second }
        }.distinct()
        val text = lines.joinToString("\n")
        val file = File(dir, "spoken.txt")
        if (!file.exists() || file.readText() != text) {
            val next = File(dir, "spoken.next.txt").apply { writeText(text) }
            Files.move(next.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE)
        }
    }

    private fun spoken(node: SemanticsNode): String? {
        val config = node.config
        if (config.contains(SemanticsProperties.InvisibleToUser) || config.contains(SemanticsProperties.HideFromAccessibility)) return null
        val described = config.getOrNull(SemanticsProperties.ContentDescription).orEmpty()
        val texts = config.getOrNull(SemanticsProperties.Text).orEmpty().map { it.text }
        val editable = config.getOrNull(SemanticsProperties.EditableText)?.text
        val label = (described.ifEmpty { texts } + listOfNotNull(editable?.takeIf { it.isNotEmpty() }))
            .filter { it.isNotBlank() }.joinToString(", ")
        val state = config.getOrNull(SemanticsProperties.StateDescription)
        val pane = config.getOrNull(SemanticsProperties.PaneTitle)
        val role = when {
            editable != null -> "text field"
            config.getOrNull(SemanticsProperties.Role) != null -> config[SemanticsProperties.Role].toString().lowercase()
            config.contains(SemanticsActions.OnClick) -> "button"
            else -> null
        }
        val disabled = config.contains(SemanticsProperties.Disabled)
        val parts = listOfNotNull(
            pane?.let { "window: $it" },
            label.ifBlank { null },
            state,
            role?.takeIf { label.isNotBlank() || state != null }?.let { if (disabled) "$it, disabled" else it },
        )
        return parts.takeIf { it.isNotEmpty() && (label.isNotBlank() || state != null || pane != null) }?.joinToString(" · ")
    }

    /** Every window's root view, the one on top last (WindowManagerGlobal's own list). */
    @Suppress("UNCHECKED_CAST")
    private fun rootViews(): List<View> {
        val global = Class.forName("android.view.WindowManagerGlobal")
        val instance = global.getMethod("getInstance").invoke(null)
        val views = global.getDeclaredField("mViews").apply { isAccessible = true }.get(instance) as List<View>
        return views.filter { it.isShown }
    }

    private fun composeViews(view: View): List<ViewRootForTest> = when {
        view is ViewRootForTest -> listOf(view)
        view is ViewGroup -> (0 until view.childCount).flatMap { composeViews(view.getChildAt(it)) }
        else -> emptyList()
    }

    private fun act(command: String) {
        val parts = command.trim().split(" ", limit = 2)
        val args = parts.getOrNull(1).orEmpty()
        val numbers by lazy { args.split(" ").mapNotNull { it.toFloatOrNull() } }
        when (parts[0]) {
            "down" -> { downTime = SystemClock.uptimeMillis(); touch(MotionEvent.ACTION_DOWN, numbers[0], numbers[1]) }
            "move" -> touch(MotionEvent.ACTION_MOVE, numbers[0], numbers[1])
            "up" -> touch(MotionEvent.ACTION_UP, numbers[0], numbers[1])
            "scroll" -> swipe(numbers[0], numbers[1], numbers[2])
            "back" -> key(KeyEvent.KEYCODE_BACK)
            "key" -> key(KeyEvent.keyCodeFromString(if (args.startsWith("KEYCODE_")) args else "KEYCODE_$args"))
            "text" -> KeyCharacterMap.load(KeyCharacterMap.VIRTUAL_KEYBOARD).getEvents(args.toCharArray())?.forEach { inject(it) }
            else -> System.err.println("live: unknown command $command")
        }
    }

    /** A wheel turn as a finger's swipe: dy notches down (positive) move the content up, as a wheel does. */
    private fun swipe(x: Float, y: Float, dy: Float) {
        val distance = (-dy * 120f).coerceIn(-1500f, 1500f)
        downTime = SystemClock.uptimeMillis()
        touch(MotionEvent.ACTION_DOWN, x, y)
        for (step in 1..10) {
            idle(16)
            touch(MotionEvent.ACTION_MOVE, x, y + distance * step / 10)
        }
        idle(16)
        touch(MotionEvent.ACTION_UP, x, y + distance)
    }

    private fun touch(action: Int, x: Float, y: Float) {
        val event = MotionEvent.obtain(downTime, SystemClock.uptimeMillis(), action, x, y, 0)
        event.source = InputDevice.SOURCE_TOUCHSCREEN
        inject(event)
        event.recycle()
    }

    private fun key(code: Int) {
        val now = SystemClock.uptimeMillis()
        inject(KeyEvent(now, now, KeyEvent.ACTION_DOWN, code, 0))
        inject(KeyEvent(now, now, KeyEvent.ACTION_UP, code, 0))
    }

    /** As the system delivers it: to the window on top where it lands (a sheet, a dialog), or the focused one for a key. */
    private fun inject(event: android.view.InputEvent) {
        InstrumentationRegistry.getInstrumentation().uiAutomation.injectInputEvent(event, true)
    }
}
