package com.ffmathy.pooparazzi.live

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Point
import android.os.Looper
import android.os.SystemClock
import android.view.InputDevice
import android.view.KeyCharacterMap
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.Magnifier
import androidx.compose.ui.platform.ViewRootForTest
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getAllSemanticsNodes
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.state.ToggleableState
import androidx.test.platform.app.InstrumentationRegistry
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.net.InetAddress
import java.net.ServerSocket
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.TimeUnit
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Implementation
import org.robolectric.annotation.Implements
import org.robolectric.shadows.ShadowDisplay
import org.robolectric.shadows.ShadowLog
import org.robolectric.shadows.ShadowSystemClock

/**
 * What the live phone (phone/LivePhone.kt) and the live watch (watch/LiveWatch.kt) share: a real app on Robolectric,
 * kept running for a person or an agent to use through a window (scripts/ail/live/Viewer.java, WatchViewer.java).
 *
 * Each turn of its [loop] it lets the real time that went by pass on the device (its clocks move with the wall clock),
 * carries out what the window sent, and, when the screen changed, writes it (every window, a sheet or dialog over the
 * app included) to screen.png in live.dir. The window sends one command per line on a local socket (live.port):
 * `down x y`, `move x y`, `up x y` (a finger, in the device's pixels), `scroll x y dy` (a swipe of dy notches),
 * `back`, `key <KEYCODE name>`, `text <characters>`, `reset …` (a fresh install: this run of the test ends and the
 * next begins, each a new app), `wait` (a step of the step clock with nothing touched), and `clock <milliseconds>` or
 * `clock real`, and `pass <time>` (`pass 5m`, `pass 1h`: that much of the device's time goes by at once, what comes
 * due in it running as it would have; [pass]): with a step clock the device's time stands still between actions and each action lets that much go
 * by, so that quick sequences (a second tap within two seconds) can be made at an agent's pace. Beside the screen it
 * writes spoken.txt, what a screen reader reads there ([writeSpoken]). It stops when live.dir/stop appears.
 *
 * Unlike a test it never waits for the main thread to go idle: with a popup open (a dropdown menu) that never happens,
 * so it runs what is due for a bounded while ([idle]), keeps frames on the clock, and draws the screen itself.
 */
abstract class LiveDevice {
    protected val dir = File(System.getProperty("live.dir").orEmpty())
    private var downTime = 0L

    /** A finger is down on the screen (between `down` and `up`). */
    protected var fingerDown = false

    /** The device's own window over the app's (a home screen, the shade), which alone is read while it shows. */
    protected open fun covering(): View? = null

    /** A `reset …` from the window: what the next install is to be. */
    protected abstract fun reset(command: String)

    /** `time …`: a fresh install whose clock starts at that time; false where the device's clock isn't its own. */
    protected open fun startAt(time: String): Boolean = false

    /** After each command. */
    protected open fun afterAct() = Unit

    /** Each turn of the loop, after the device's time has passed. */
    protected open fun everyTurn() = Unit

    /** Opens the log and the window's socket, for this install. */
    protected fun begin() {
        dir.mkdirs()
        ShadowLog.stream = java.io.PrintStream(java.io.FileOutputStream(File(dir, "logcat.txt"), true), true)
        listen()
        commands().clear()
        watch(dir)
    }

    /** When the step clock began to hold the device's time: real time and the device's uptime, both in ms. */
    private var heldAt: Pair<Long, Long>? = null

    /** Runs the device until the window asks for a fresh install (`reset`) or live.dir/stop appears. */
    protected fun loop() {
        // Real time, which Robolectric leaves alone (it moves the device's own clocks only as the looper idles).
        var last = System.nanoTime() / 1_000_000
        var lastShot = 0L
        var previous: ByteArray? = null
        var frames = 0
        while (!File(dir, "stop").exists()) {
            beat = System.nanoTime()
            var acted = false
            while (true) {
                val command = commands().poll() ?: break
                val words = command.trim().split(" ")
                if (words[0] == "reset") {
                    reset(command)
                    // A new install starts on real time: on a stepped clock its first calls to the other device would
                    // take long to time out, and what the app saves waits for them.
                    System.clearProperty("live.clock")
                    heldAt = null
                    println("live: a fresh install after $frames frames")
                    return
                }
                if (words[0] == "time") {
                    // `time 2026-12-24 02:46` (ail's run.app.clock.set): a fresh install whose clock starts then, as
                    // the Logs box's `at` does. Only a device whose clock is its own takes it (the watch's follows).
                    if (!startAt(command.substringAfter(" ", "").trim())) { System.err.println("live: unknown command $command"); continue }
                    System.clearProperty("live.clock")
                    heldAt = null
                    println("live: a fresh install at ${command.substringAfter(" ")} after $frames frames")
                    return
                }
                if (words[0] == "clock") {
                    val held = stepMillis() != null
                    System.setProperty("live.clock", words.getOrNull(1)?.toLongOrNull()?.toString() ?: "real")
                    if (!held && stepMillis() != null) {
                        heldAt = System.nanoTime() / 1_000_000 to SystemClock.uptimeMillis()
                    } else if (held && stepMillis() == null) {
                        // Back on real time, the device catches up the time the step clock held still, so that its
                        // clock and the time the system shows (the watch's time, the status bar) agree again.
                        heldAt?.let { (real, uptime) ->
                            val lag = (System.nanoTime() / 1_000_000 - real) - (SystemClock.uptimeMillis() - uptime)
                            if (lag > 0) idle(lag)
                        }
                        heldAt = null
                    }
                    writeStatus()
                    continue
                }
                if (words[0] == "pass") {
                    // `pass 5m`, `pass 1h`, `pass 90m`: that much of the device's time goes by at once, a minute at a
                    // time, and what comes due in it (the minute's ticks, alarms, timers, scheduled work) runs as it
                    // would have, without waiting for it in real time.
                    val minutes = Regex("""(?:(\d+)h)?(?:(\d+)m)?""").matchEntire(words.getOrNull(1).orEmpty())
                        ?.let { m -> (m.groupValues[1].ifEmpty { "0" }.toLong() * 60 + m.groupValues[2].ifEmpty { "0" }.toLong()) }
                    if (minutes == null || minutes <= 0 || minutes > 48 * 60) { System.err.println("live: unknown command $command"); continue }
                    runCatching { pass(minutes * 60_000) }.onFailure { problem(command, it) }
                    // Said once the time has gone by, for what waits on it (scripts/ail/clock.sh).
                    File(dir, "passed").writeText("$minutes\n")
                    acted = true
                    continue
                }
                runCatching { act(command) }.onFailure { problem(command, it) }
                runCatching { afterAct() }.onFailure { problem("after $command", it) }
                acted = true
                // A finger still down (`down`, `move`) is the action going on, as long as a quick tap's touch; the
                // step comes when it lifts.
                val step = stepMillis()
                if (step == null) idle(0) else if (words[0] == "down" || words[0] == "move") idle(TOUCH_MILLIS) else idle(step, step = true)
            }
            val now = System.nanoTime() / 1_000_000
            // With the step clock the device's time stands still between actions: each one lets its step go by.
            if (stepMillis() == null) idle(now - last) else idle(0)
            last = now
            runCatching { everyTurn() }.onFailure { problem("the system", it) }
            // The screen, a few times a second, and at once after a command.
            if (acted || now - lastShot >= 250) {
                lastShot = now
                // A shot or a screen reader's list that fails is skipped, never the end of the install.
                runCatching { previous = shoot(previous)?.also { frames++ } ?: previous }.onFailure { problem("screenshot", it) }
                runCatching { writeSpoken() }.onFailure { problem("screen reader", it) }
            }
            Thread.sleep(15)
        }
        println("live: stopped after $frames frames")
    }

    /** status.txt in live.dir, for the window: the device's region and its clock, and what its install was made with. */
    protected abstract fun writeStatus()

    /** What failed, in live.dir's problems.txt (the window doesn't show it; Gradle keeps the run's own output to its end). */
    protected fun problem(what: String, e: Throwable) {
        File(dir, "problems.txt").appendText("$what: ${e.stackTraceToString().lines().filter { !it.trim().startsWith("at org.junit") && !it.trim().startsWith("at java.base") }.take(60).joinToString("\n")}\n\n")
    }

    /** The phone's time each action lets go by with the step clock, or null on real time. */
    protected fun stepMillis(): Long? = System.getProperty("live.clock")?.toLongOrNull()

    /**
     * Lets [millis] of the phone's time go by, and runs what is due, for at most a fifth of a second of real time (five
     * seconds for a step of the step clock).
     * Robolectric's own idle runs until nothing is due, which never happens while a popup (a dropdown menu) is open:
     * its window keeps posting work for the same instant.
     */
    protected fun idle(millis: Long, step: Boolean = false) {
        // A step of the step clock runs all its frames (the clock then stands still, so whatever animation was left
        // would wait for the next action); a popup's endless frames still end it.
        val deadline = System.nanoTime() + if (step) 6_000_000_000 else 200_000_000
        val end = SystemClock.uptimeMillis() + millis
        // A frame comes as the clock passes a vsync, so the clock moves a frame at a time, running what is due.
        while (true) {
            runDue(deadline)
            val now = SystemClock.uptimeMillis()
            if (now >= end || System.nanoTime() >= deadline) break
            val frame = minOf(FRAME_MILLIS, end - now)
            // A step also takes its time for real, so that work on other threads (the database) comes back inside it.
            if (step) Thread.sleep(frame)
            ShadowSystemClock.advanceBy(frame, TimeUnit.MILLISECONDS)
        }
        val now = SystemClock.uptimeMillis()
        if (now < end) ShadowSystemClock.advanceBy(end - now, TimeUnit.MILLISECONDS)
    }

    /**
     * Lets [millis] of the device's time go by at once: a minute at a time, each running what came due in it on the
     * main thread and in the system ([everyTurn]: alarms, scheduled work, notifications), so that a minute's tick, a
     * timer and a notice see every minute pass, as on a phone left alone that long. [passed] then tells the device.
     */
    protected fun pass(millis: Long) {
        passing = true
        // All but the last second a minute at a time; the last second frame by frame, as a step does, so that what the
        // last minute's tick set off (a widget's redraw, which waits a few frames) is done when the time has passed.
        var left = millis - SETTLE_MILLIS
        while (left > 0) {
            val chunk = minOf(60_000L, left)
            idle(chunk)
            runCatching { everyTurn() }.onFailure { problem("the system", it) }
            left -= chunk
        }
        idle(SETTLE_MILLIS, step = true)
        runCatching { everyTurn() }.onFailure { problem("the system", it) }
        passing = false
        passed(millis)
        // On the step clock the catch-up at `clock real` must not count this as time the clock held still.
        heldAt = heldAt?.let { (real, uptime) -> real to uptime + millis }
    }

    /** A [pass] is going on: the system runs what came due each minute, however little real time went by. */
    protected var passing = false

    /** The device's time went [millis] ahead of the wall clock's at once ([pass]): the phone tells the watch. */
    protected open fun passed(millis: Long) = Unit

    /** Runs the main thread's work that is due by now, until [deadline]. */
    private fun runDue(deadline: Long) {
        val looper = shadowOf(Looper.getMainLooper())
        while (System.nanoTime() < deadline) {
            val next = looper.nextScheduledTaskTime.toMillis()
            if (next == 0L || next > SystemClock.uptimeMillis()) return
            looper.runOneTask()
        }
    }

    /** Writes screen.png when it differs from [previous]; returns what it wrote, or null when nothing changed. */
    private fun shoot(previous: ByteArray?): ByteArray? {
        val next = File(dir, "screen.next.png")
        // Every window, as the system composes them. Not Roborazzi's screen capture: that waits for the main thread to go
        // idle and for a frame, which never come from here.
        val shot = screenshot()
        next.outputStream().use { shot.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, it) }
        shot.recycle()
        val bytes = next.readBytes()
        if (previous != null && bytes.contentEquals(previous)) return null
        Files.move(next.toPath(), File(dir, "screen.png").toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE)
        return bytes
    }

    /**
     * The screen, as Robolectric's own screenshot (UiAutomation.takeScreenshot) draws it: each window's root view where
     * it sits, the bottom one first; and, as Android's compositor does, a window that dims behind it (a dialog) first
     * dims what is under it by its dimAmount. Robolectric's leaves the dim out, so a dialog showed over an undimmed
     * screen, unlike on a phone (AddBaby and RemoveBaby's look: "a dialog over the settings screen with a color.scrim").
     */
    @Suppress("UNCHECKED_CAST")
    private fun screenshot(): Bitmap {
        val automation = Class.forName("org.robolectric.shadows.ShadowUiAutomation")
        val root = Class.forName("org.robolectric.shadows.ShadowUiAutomation\$Root")
        val roots = automation.getDeclaredMethod("getViewRoots").apply { isAccessible = true }.invoke(null) as List<Any>
        val draw = automation.getDeclaredMethod("drawIntoBitmap", Bitmap::class.java, root).apply { isAccessible = true }
        val view = root.getDeclaredMethod("getRootView").apply { isAccessible = true }
        val params = root.getDeclaredField("params").apply { isAccessible = true }
        val location = root.getDeclaredField("locationOnScreen").apply { isAccessible = true }
        val size = Point().also { ShadowDisplay.getDefaultDisplay().getRealSize(it) }
        val screen = Bitmap.createBitmap(size.x, size.y, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(screen)
        for (window in roots.reversed().filter { (view.invoke(it) as View).isShown }) {
            val layout = params.get(window) as WindowManager.LayoutParams
            if (layout.flags and WindowManager.LayoutParams.FLAG_DIM_BEHIND != 0) {
                canvas.drawColor(Color.argb((layout.dimAmount.coerceIn(0f, 1f) * 255).toInt(), 0, 0, 0))
            }
            val v = view.invoke(window) as View
            // On the step clock no frame comes between actions, so a screen rebuilt since the last one (the home screen
            // redrawn for a widget's update) would wait unlaid, and show as an empty window: lay it out where it is.
            if (stepMillis() != null && v.isLayoutRequested && v.width > 0 && v.height > 0) runCatching {
                v.measure(
                    View.MeasureSpec.makeMeasureSpec(v.width, View.MeasureSpec.EXACTLY),
                    View.MeasureSpec.makeMeasureSpec(v.height, View.MeasureSpec.EXACTLY),
                )
                v.layout(v.left, v.top, v.right, v.bottom)
            }.onFailure { problem("layout of ${v.javaClass.simpleName}", it) }
            // A window that can't be drawn (a text selection's magnifier or toolbar, which Robolectric can't draw) is
            // left out of the shot; the app goes on.
            val drawn = Bitmap.createBitmap(v.width.coerceAtLeast(1), v.height.coerceAtLeast(1), Bitmap.Config.ARGB_8888)
            runCatching {
                draw.invoke(null, drawn, window)
                val at = location.get(window) as Point
                canvas.drawBitmap(drawn, at.x.toFloat(), at.y.toFloat(), null)
            }.onFailure { problem("screenshot of ${v.javaClass.simpleName}", it) }
            drawn.recycle()
        }
        return screen
    }

    /**
     * What a screen reader (TalkBack) reads on the screen now, as spoken.txt in live.dir: one line per thing it stops
     * at, top to bottom, the way Compose merges a button with its text, with its role when it can be tapped. Every
     * window (a sheet or dialog over the app) is read, the one on top last.
     */
    private fun writeSpoken() {
        // The window on top first (a dialog, a sheet), as TalkBack reads it, then what lies under it.
        // The system's screens (the home screen, the shade) cover the app: what is under them is not read.
        val roots = covering()?.let { listOf(it) } ?: rootViews().reversed()
        val lines = roots.flatMap { root ->
            val compose = composeViews(root)
            if (compose.isEmpty()) plainSpoken(root) else compose.flatMap { view ->
                view.semanticsOwner.getAllSemanticsNodes(mergingEnabled = true)
                    // By where each sits on the whole screen, scrolled out of view or not (boundsInWindow is clipped to
                    // what shows, which puts all that is scrolled away at the visible edge, out of order).
                    .mapNotNull { node -> spoken(node)?.let { node.positionInWindow to it } }
                    .sortedWith(compareBy({ it.first.y.toInt() / 8 }, { it.first.x }))
                    .map { it.second }
            }
        }.let { all -> all.filterIndexed { i, line -> i == 0 || all[i - 1] != line } }
        val text = lines.joinToString("\n")
        val file = File(dir, "spoken.txt")
        if (!file.exists() || file.readText() != text) {
            val next = File(dir, "spoken.next.txt").apply { writeText(text) }
            Files.move(next.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE)
        }
    }

    /**
     * What TalkBack reads in plain Android views (the system's screens, a widget, a notification): a view that can be
     * tapped is read as one button, its spoken name or else the texts inside it; otherwise each text on its own.
     */
    private fun plainSpoken(view: View): List<String> {
        if (!view.isShown || view.importantForAccessibility == View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS) return emptyList()
        val described = view.contentDescription?.toString()?.takeIf { it.isNotBlank() }
        fun texts(v: View): List<String> = when {
            !v.isShown -> emptyList()
            v.contentDescription?.isNotBlank() == true && v !== view -> listOf(v.contentDescription.toString())
            v is android.widget.TextView -> listOfNotNull(v.text?.toString()?.takeIf { it.isNotBlank() })
            v is ViewGroup -> (0 until v.childCount).flatMap { texts(v.getChildAt(it)) }
            else -> emptyList()
        }
        fun tappable(v: View) = v.isClickable && v.hasOnClickListeners()
        fun holdsTappable(v: View): Boolean = v is ViewGroup && (0 until v.childCount).any { v.getChildAt(it).let { c -> c.isShown && (tappable(c) || holdsTappable(c)) } }
        // A tappable view holding others (a widget's background around its buttons): TalkBack reads them each, and it
        // as a button of its own when it has a name.
        if (tappable(view) && view is ViewGroup && holdsTappable(view)) {
            // Its own name: what it says outside the buttons in it (a notification's title and text).
            fun own(v: View): List<String> = when {
                !v.isShown || (v !== view && tappable(v)) -> emptyList()
                v !== view && v.contentDescription?.isNotBlank() == true -> listOf(v.contentDescription.toString())
                v is android.widget.TextView -> listOfNotNull(v.text?.toString()?.takeIf { it.isNotBlank() })
                v is ViewGroup -> (0 until v.childCount).flatMap { own(v.getChildAt(it)) }
                else -> emptyList()
            }
            fun inner(v: View): List<String> = when {
                !v.isShown -> emptyList()
                tappable(v) -> plainSpoken(v)
                v is ViewGroup -> (0 until v.childCount).flatMap { inner(v.getChildAt(it)) }
                else -> emptyList()
            }
            val name = described ?: own(view).joinToString(", ").replace('\n', ' ').ifBlank { null }
            return listOfNotNull(name?.let { "$it · button" }) + (0 until view.childCount).flatMap { inner(view.getChildAt(it)) }
        }
        if (tappable(view)) {
            val label = described ?: texts(view).joinToString(", ").ifBlank { null } ?: return emptyList()
            return listOf("${label.replace('\n', ' ')} · button")
        }
        if (described != null && view.importantForAccessibility != View.IMPORTANT_FOR_ACCESSIBILITY_NO) return listOf(described)
        if (view is android.widget.TextView) return listOfNotNull(view.text?.toString()?.takeIf { it.isNotBlank() }?.replace('\n', ' '))
        if (view is ViewGroup) return (0 until view.childCount).flatMap { plainSpoken(view.getChildAt(it)) }
        return emptyList()
    }

    private fun spoken(node: SemanticsNode): String? {
        val config = node.config
        if (config.contains(SemanticsProperties.InvisibleToUser) || config.contains(SemanticsProperties.HideFromAccessibility)) return null
        val described = config.getOrNull(SemanticsProperties.ContentDescription).orEmpty()
        val texts = config.getOrNull(SemanticsProperties.Text).orEmpty().map { it.text }
        val editable = config.getOrNull(SemanticsProperties.EditableText)?.text
        val label = (described.ifEmpty { texts } + listOfNotNull(editable?.takeIf { it.isNotEmpty() }))
            .filter { it.isNotBlank() }.joinToString(", ")
        // As TalkBack says them: a checkbox or switch's state, and a chosen tab or option.
        val state = config.getOrNull(SemanticsProperties.StateDescription)
            ?: when (config.getOrNull(SemanticsProperties.ToggleableState)) {
                ToggleableState.On -> "checked"
                ToggleableState.Off -> "not checked"
                ToggleableState.Indeterminate -> "partly checked"
                null -> if (config.getOrNull(SemanticsProperties.Selected) == true) "selected" else null
            }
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
    protected fun rootViews(): List<View> {
        val global = Class.forName("android.view.WindowManagerGlobal")
        val instance = global.getMethod("getInstance").invoke(null)
        val views = global.getDeclaredField("mViews").apply { isAccessible = true }.get(instance) as List<View>
        return views.filter { it.isShown }
    }

    protected fun composeViews(view: View): List<ViewRootForTest> = when {
        view is ViewRootForTest -> listOf(view)
        view is ViewGroup -> (0 until view.childCount).flatMap { composeViews(view.getChildAt(it)) }
        else -> emptyList()
    }

    /** A wheel turn as a finger's swipe: dy notches down (positive) move the content up, as a wheel does. */
    protected fun swipe(x: Float, y: Float, dy: Float) {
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

    /**
     * What the screen reader reads as [text] (as spoken.txt lists it, without its role: "Allow" for "Allow · button"),
     * else the first that starts with it: in the app, the middle of it on the screen; on the device's own screens, its
     * view.
     */
    private fun whereReads(text: String): Any? {
        val roots = covering()?.let { listOf(it) } ?: rootViews().reversed()
        val found = mutableListOf<Pair<String, Any>>()
        for (root in roots) {
            for (compose in composeViews(root)) {
                // Bounds in its window, and where that window sits on the screen (a sheet's, a dialog's).
                val window = IntArray(2).also { compose.view.rootView.getLocationOnScreen(it) }
                for (node in compose.semanticsOwner.getAllSemanticsNodes(mergingEnabled = true)) {
                    val said = spoken(node)?.substringBefore(" · ") ?: continue
                    val b = node.boundsInWindow
                    found += said to ((b.left + b.right) / 2 + window[0] to (b.top + b.bottom) / 2 + window[1])
                }
            }
            fun walk(v: View) {
                if (!v.isShown) return
                val said = v.contentDescription?.toString() ?: (v as? android.widget.TextView)?.text?.toString()
                if (!said.isNullOrBlank()) found += said to v
                (v as? ViewGroup)?.let { g -> (0 until g.childCount).forEach { walk(g.getChildAt(it)) } }
            }
            if (composeViews(root).isEmpty()) walk(root)
        }
        return (found.firstOrNull { it.first == text } ?: found.firstOrNull { it.first.startsWith(text) })?.second
    }

    protected fun touch(action: Int, x: Float, y: Float) {
        // A finger, as a phone's touchscreen reports it: the short obtain() leaves the tool unknown, which Compose
        // takes for something other than a touch (a chart's second tap on a picked bar, which clears it, counts only a
        // finger's).
        val pointer = MotionEvent.PointerProperties().apply { id = 0; toolType = MotionEvent.TOOL_TYPE_FINGER }
        val coords = MotionEvent.PointerCoords().apply { this.x = x; this.y = y; pressure = 1f; size = 1f }
        val event = MotionEvent.obtain(
            downTime, SystemClock.uptimeMillis(), action, 1, arrayOf(pointer), arrayOf(coords),
            0, 0, 1f, 1f, 0, 0, InputDevice.SOURCE_TOUCHSCREEN, 0,
        )
        inject(event)
        event.recycle()
    }

    protected fun key(code: Int) {
        val now = SystemClock.uptimeMillis()
        inject(KeyEvent(now, now, KeyEvent.ACTION_DOWN, code, 0))
        inject(KeyEvent(now, now, KeyEvent.ACTION_UP, code, 0))
    }

    /** As the system delivers it: to the window on top where it lands (a sheet, a dialog), or the focused one for a key. */
    protected fun inject(event: android.view.InputEvent) {
        InstrumentationRegistry.getInstrumentation().uiAutomation.injectInputEvent(event, true)
    }

    /**
     * Forgets the app's DataStores (its settings among them). They are one per process, and every install here runs in
     * this one, so the next install would read the last one's settings (its baby's name) from memory.
     */
    protected fun forgetDataStores() {
        for (field in Class.forName("com.ffmathy.pooparazzi.core.CoreKt").declaredFields) {
            if (!field.name.endsWith("\$delegate")) continue
            field.isAccessible = true
            val delegate = field.get(null) ?: continue
            delegate.javaClass.declaredFields.firstOrNull { it.name == "INSTANCE" }?.apply { isAccessible = true; set(delegate, null) }
        }
    }

    /** Carries out one command from the window; a device adds its own ([LivePhone]'s Home and Shade). */
    protected open fun act(command: String) {
        val parts = command.trim().split(" ", limit = 2)
        val args = parts.getOrNull(1).orEmpty()
        val numbers by lazy { args.split(" ").mapNotNull { it.toFloatOrNull() } }
        when (parts[0]) {
            "down" -> { fingerDown = true; downTime = SystemClock.uptimeMillis(); touch(MotionEvent.ACTION_DOWN, numbers[0], numbers[1]) }
            "move" -> touch(MotionEvent.ACTION_MOVE, numbers[0], numbers[1])
            "up" -> { fingerDown = false; touch(MotionEvent.ACTION_UP, numbers[0], numbers[1]) }
            "scroll" -> swipe(numbers[0], numbers[1], numbers[2])
            // A long press (the window's right-click): the finger held still for 0.6 s, then lifted.
            "hold" -> {
                fingerDown = true; downTime = SystemClock.uptimeMillis(); touch(MotionEvent.ACTION_DOWN, numbers[0], numbers[1])
                idle(HOLD_MILLIS)
                fingerDown = false; touch(MotionEvent.ACTION_UP, numbers[0], numbers[1])
            }
            "back" -> key(KeyEvent.KEYCODE_BACK)
            "key" -> key(KeyEvent.keyCodeFromString(if (args.startsWith("KEYCODE_")) args else "KEYCODE_$args"))
            // A step of the clock with nothing touched (the window's Wait a step).
            "wait" -> Unit
            // A tap on what the screen reader reads as starting with the text (`press Start sleep`), for a script that
            // drives the device without an agent (scripts/ail/smoke-live.sh): the window never sends it.
            "press" -> when (val at = whereReads(args) ?: error("nothing on the screen reads \"$args\"")) {
                // A view of the device's own screens (the home screen, a prompt: the harness's, not the app's) is clicked.
                is View -> generateSequence(at) { it.parent as? View }.firstOrNull { it.isClickable }?.performClick()
                    ?: error("\"$args\" can't be tapped")
                else -> {
                    val (x, y) = at as Pair<*, *>
                    fingerDown = true; downTime = SystemClock.uptimeMillis(); touch(MotionEvent.ACTION_DOWN, x as Float, y as Float)
                    idle(TOUCH_MILLIS)
                    fingerDown = false; touch(MotionEvent.ACTION_UP, x, y)
                }
            }
            "text" -> KeyCharacterMap.load(KeyCharacterMap.VIRTUAL_KEYBOARD).getEvents(args.toCharArray())?.forEach { inject(it) }
            else -> System.err.println("live: unknown command $command")
        }
    }

    companion object {
        const val TOUCH_MILLIS = 20L
        /** The last second of a [pass], run frame by frame. */
        const val SETTLE_MILLIS = 1_000L
        const val FRAME_MILLIS = 16L
        /** A long press: longer than Android's 0.5 s (ViewConfiguration's long-press timeout) and a launcher's. */
        const val HOLD_MILLIS = 600L

        /**
         * The commands from the window, kept outside Robolectric's sandbox (in the system properties) so that they and
         * the socket outlive each install.
         */
        @Suppress("UNCHECKED_CAST")
        /** When the loop last went round, as System.nanoTime: the watchdog's ([watch]) sign of life. */
        @Volatile private var beat = System.nanoTime()
        private var watching = false

        /**
         * A device that stops answering (its loop stuck, so its screen no longer changes) writes every thread's stack to
         * .ail/stuck once it has gone a minute without a turn: outside live.dir, which the next start clears, so what it
         * was stuck on is there after the run.
         */
        @Synchronized
        fun watch(dir: File) {
            beat = System.nanoTime()
            if (watching) return
            watching = true
            val stuck = File(dir.absoluteFile.parentFile, "stuck").apply { mkdirs() }
            Thread {
                var reported = 0L
                while (true) {
                    Thread.sleep(5_000)
                    val since = beat
                    if (File(dir, "stop").exists() || since == reported || System.nanoTime() - since < 60_000_000_000L) continue
                    reported = since
                    val dump = Thread.getAllStackTraces().entries.joinToString("\n") { (t, frames) ->
                        "\"${t.name}\" ${t.state}\n" + frames.take(80).joinToString("") { "    at $it\n" }
                    }
                    val name = "${dir.name}-${java.text.SimpleDateFormat("HHmmss").format(java.util.Date())}.txt"
                    File(stuck, name).writeText(dump)
                    File(dir, "problems.txt").appendText("stuck for a minute: every thread's stack is in ${File(stuck, name)}\n\n")
                    println("live: stuck for a minute; threads in ${File(stuck, name)}")
                }
            }.apply { isDaemon = true; name = "live-watchdog" }.start()
        }

        fun commands(): ConcurrentLinkedQueue<String> =
            System.getProperties().computeIfAbsent("live.commands") { ConcurrentLinkedQueue<String>() } as ConcurrentLinkedQueue<String>

        /** Listens once on live.port: each line from a window that connects becomes a command. */
        fun listen() {
            if (System.getProperties().putIfAbsent("live.listening", "yes") != null) return
            val queue = commands()
            val port = System.getProperty("live.port")?.toIntOrNull() ?: 47811
            val server = ServerSocket(port, 4, InetAddress.getLoopbackAddress())
            Thread {
                while (true) {
                    val socket = server.accept()
                    Thread {
                        socket.use { s ->
                            BufferedReader(InputStreamReader(s.getInputStream(), Charsets.UTF_8)).lineSequence().forEach { queue.add(it) }
                        }
                    }.apply { isDaemon = true }.start()
                }
            }.apply { isDaemon = true; name = "live device commands" }.start()
        }
    }
}

/**
 * The magnifier a text selection shows over a field (a double-click, a long press) is left out: Robolectric has no
 * surface for it, so its dismissal throws, which ended the install and left every later one blank.
 */
@Implements(Magnifier::class)
class NoMagnifier {
    @Implementation protected fun show(sourceCenterX: Float, sourceCenterY: Float) = Unit

    @Implementation
    protected fun show(sourceCenterX: Float, sourceCenterY: Float, magnifierCenterX: Float, magnifierCenterY: Float) = Unit

    @Implementation protected fun dismiss() = Unit

    @Implementation protected fun update() = Unit
}
