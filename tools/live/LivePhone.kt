package com.ffmathy.pooparazzi.live

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Point
import android.os.Looper
import android.os.SystemClock
import android.widget.Magnifier
import android.view.InputDevice
import android.view.KeyCharacterMap
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.compose.ui.platform.ViewRootForTest
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsNode
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getAllSemanticsNodes
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.state.ToggleableState
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.IdlingPolicies
import androidx.test.platform.app.InstrumentationRegistry
import com.ffmathy.pooparazzi.phone.MainActivity
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.net.InetAddress
import java.net.ServerSocket
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.Locale
import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.TimeUnit
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.robolectric.shadows.ShadowDisplay
import org.junit.runner.RunWith
import androidx.test.core.app.ApplicationProvider
import com.ffmathy.pooparazzi.core.Core
import com.ffmathy.pooparazzi.core.CoreGraph
import com.ffmathy.pooparazzi.core.data.Clock
import com.ffmathy.pooparazzi.core.model.BreastSide
import com.ffmathy.pooparazzi.core.model.Entry
import com.ffmathy.pooparazzi.core.model.FeedType
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import com.ffmathy.pooparazzi.core.sample.SampleData
import kotlinx.coroutines.runBlocking
import com.ffmathy.pooparazzi.phone.system.SystemSurfaces
import com.ffmathy.pooparazzi.phone.account.AppAccounts
import org.robolectric.ParameterizedRobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.annotation.Implementation
import org.robolectric.annotation.Implements
import org.robolectric.shadows.ShadowChoreographer
import org.robolectric.shadows.ShadowLog
import org.robolectric.shadows.ShadowSystemClock

/**
 * The phone app, live: the real app (PooparazziApp and MainActivity) on Robolectric, as the app's tests run it, kept
 * running for a person or an agent to use through a window (scripts/ail/live/Viewer.java, started by
 * scripts/ail/run-live.sh). It is a test only to run on the test classpath: Gradle runs it when asked
 * (-Plive.dir, which scripts/ail/run-live.sh passes), never with the other tests. The app's log goes to logcat.txt.
 *
 * Each turn of its loop it lets the real time that went by pass on the phone (its clocks move with the wall clock),
 * carries out what the window sent, and, when the screen changed, writes it (every window, a sheet or dialog over the
 * app included) to screen.png in live.dir. The window sends one command per line on a local socket (live.port):
 * `down x y`, `move x y`, `up x y` (a finger, in the phone's pixels), `scroll x y dy` (a swipe of dy notches),
 * `back`, `key <KEYCODE name>`, `text <characters>`, `reset [language-REGION [week]] [logs <logs>]`: a fresh install
 * (the app's data gone, the app started again, as each run of this test is a new install, on a phone in that region;
 * with `week`, with the last nine days of the sample history logged; with `logs`, with those logged, as [logGiven]
 * reads them), `wait` (a step of the step clock with nothing touched), and
 * `clock <milliseconds>` or `clock real`: with a step clock the phone's time stands still between actions and each
 * action lets that much go by, so that quick sequences (a second tap within two seconds, a tap within 600 ms) can be
 * made at an agent's pace. Beside the screen it writes spoken.txt, what a screen reader reads there ([writeSpoken]), which the window shows next to the phone. It stops when live.dir/stop appears.
 *
 * Unlike a test it never waits for the main thread to go idle: with a popup open (a dropdown menu) that never happens,
 * so it runs what is due for a bounded while ([idle]), keeps frames on the clock, and draws the screen itself.
 */
@RunWith(ParameterizedRobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w390dp-h844dp-night-hdpi", shadows = [NoMagnifier::class])
class LivePhone(@Suppress("unused") private val install: Int) {
    private val dir = File(System.getProperty("live.dir").orEmpty())
    private var downTime = 0L
    private lateinit var system: SystemUi

    /** A finger is down on the screen (between `down` and `up`). */
    private var fingerDown = false

    /** The finger went down at the top edge: a pull of the shade, not a touch for the app. */
    private var pulling = false

    /**
     * The app's backend for this install. Without `backup`, the build without one (no Firebase configuration), as the
     * app's tests run. With it, the build with a backup, on the local Firebase emulators
     * (scripts/ail/firebase-emulators.sh), emptied first: no accounts, no families, no sign-in emails.
     */
    private fun backend() {
        // What was shared from the last install (an invite) went to its family, which is gone with it.
        File(dir, "shared.txt").delete()
        if (System.getProperty("live.backup") == "on") {
            System.clearProperty(AppAccounts.DISABLED_PROPERTY)
            System.setProperty("pooparazzi.firebase.emulators", "${SystemUi.AUTH}:${SystemUi.FIRESTORE.substringAfter(':')}")
            runCatching { SystemUi.clearBackend() }.onFailure {
                File(dir, "logs.txt").appendText("\nThe backup's emulators don't answer: start them with scripts/ail/firebase-emulators.sh ($it)")
                problem("emptying the backend", it)
            }
        } else {
            System.setProperty(AppAccounts.DISABLED_PROPERTY, "true")
            System.clearProperty("pooparazzi.firebase.emulators")
        }
    }

    @Test
    fun run() {
        assumeTrue("run by scripts/ail/run-live.sh", System.getProperty("live.dir").orEmpty().isNotBlank())
        // Each run is one install. At a stop the rest (a thousand fresh installs, each a new app) would only take
        // time: the process ends, and Gradle's report of an unfinished run does not matter here.
        if (File(dir, "stop").exists()) Runtime.getRuntime().halt(0)
        dir.mkdirs()
        ShadowLog.stream = java.io.PrintStream(java.io.FileOutputStream(File(dir, "logcat.txt"), true), true)
        IdlingPolicies.setMasterPolicyTimeout(1, TimeUnit.DAYS)
        listen()
        commands().clear()
        // The phone's region and language, as the window's Fresh install chose (`reset en-GB`): US English at first.
        val tag = System.getProperty("live.locale") ?: "en-US"
        val locale = Locale.forLanguageTag(tag)
        RuntimeEnvironment.setQualifiers("+${locale.language}-r${locale.country}")
        Locale.setDefault(locale)
        writeStatus()
        backend()
        val graph = phoneClock()
        try {
            if (System.getProperty("live.week") == "yes") logWeek(graph)
            System.getProperty("live.logs")?.let { logGiven(graph, it) } ?: File(dir, "logs.txt").delete()
        } catch (e: Exception) {
            // Kept, what failed would fail every install after this one too, until none were left.
            System.clearProperty("live.logs")
            System.clearProperty("live.week")
            File(dir, "logs.txt").writeText("The logs could not be logged, so New will log none until they are typed again: $e")
            throw e
        }
        try {
            system = SystemUi(ApplicationProvider.getApplicationContext(), dir, ::problem)
            system.start(ActivityScenario.launch(MainActivity::class.java))
            try {
                // From here frames come as the phone's clock passes their vsync, as on a phone, never by themselves: an
                // animation that asks for frame after frame (a popup's) would otherwise move the clock on with each
                // one and keep an idle main thread (which the screenshot waits for) from ever coming.
                ShadowChoreographer.setPaused(true)
                try {
                    loop()
                } catch (e: Throwable) {
                    problem("the install", e)
                    throw e
                }
            } finally {
                runCatching { system.scenario.close() }
            }
        } finally {
            // As the app's tests do between installs.
            Core.reset()
            AppAccounts.reset()
            forgetDataStores()
        }
        if (File(dir, "stop").exists()) Runtime.getRuntime().halt(0)
    }

    private fun loop() {
        // Real time, which Robolectric leaves alone (it moves the phone's own clocks only as the looper idles).
        var last = System.nanoTime() / 1_000_000
        var lastShot = 0L
        var previous: ByteArray? = null
        var frames = 0
        while (!File(dir, "stop").exists()) {
            var acted = false
            while (true) {
                val command = commands().poll() ?: break
                val words = command.trim().split(" ")
                if (words[0] == "reset") {
                    val head = command.substringBefore(" logs ").trim().split(" ")
                    head.getOrNull(1)?.let { System.setProperty("live.locale", it) }
                    // `reset en-US week`: with the last week and a bit of logs, for what needs days of them.
                    if ("week" in head.drop(2)) System.setProperty("live.week", "yes") else System.clearProperty("live.week")
                    // `reset en-US backup`: the build with a backup, on the Firebase emulators.
                    if ("backup" in head.drop(2)) System.setProperty("live.backup", "on") else System.clearProperty("live.backup")
                    // `reset en-US logs food 1d 08:00; …`: with the logs a scenario's Given names.
                    val logs = command.substringAfter(" logs ", "").trim()
                    if (logs.isNotEmpty()) System.setProperty("live.logs", logs) else System.clearProperty("live.logs")
                    // A new install starts on real time: on a stepped clock its first calls to the watch (which this
                    // phone lacks) would never time out, and what the app saves waits for them.
                    System.clearProperty("live.clock")
                    println("live: a fresh install after $frames frames")
                    return
                }
                if (words[0] == "clock") {
                    System.setProperty("live.clock", words.getOrNull(1)?.toLongOrNull()?.toString() ?: "real")
                    writeStatus()
                    continue
                }
                runCatching { act(command) }.onFailure { problem(command, it) }
                runCatching { system.tick() }.onFailure { problem("the system", it) }
                acted = true
                // A finger still down (`down`, `move`) is the action going on, as long as a quick tap's touch; the
                // step comes when it lifts.
                val step = stepMillis()
                if (step == null) idle(0) else if (words[0] == "down" || words[0] == "move") idle(TOUCH_MILLIS) else idle(step, step = true)
            }
            val now = System.nanoTime() / 1_000_000
            // With the step clock the phone's time stands still between actions: each one lets its step go by.
            if (stepMillis() == null) idle(now - last) else idle(0)
            last = now
            runCatching { system.tick(); system.runDue(); system.refresh(fingerDown) }.onFailure { problem("the system", it) }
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

    /**
     * Builds the app's core again as PooparazziApp did, with a clock that follows the phone's own (its uptime from
     * now on, from the wall clock's time now) in place of the wall clock, which Robolectric leaves alone: else the
     * times the app writes (a log's stamp, the 5 s in which a repeat is refused) would run on while the step clock
     * holds the phone's time still.
     */
    private fun phoneClock(): CoreGraph {
        val app = ApplicationProvider.getApplicationContext<android.app.Application>()
        val wall = System.currentTimeMillis()
        val uptime = SystemClock.uptimeMillis()
        val clock = Clock { wall + SystemClock.uptimeMillis() - uptime }
        // The app's start set its accounts up before this install's backend was chosen ([backend]): again, for it.
        AppAccounts.reset()
        val backend = AppAccounts.init(app)
        Core.reset()
        val graph = Core.init(app, clock = clock, cloud = backend, migrate = true)
        AppAccounts.start(graph)
        graph.adoptBabiesFromEntries()
        SystemSurfaces.start(app, graph)
        return graph
    }

    /**
     * The sample history the app's screenshots use (SampleData.history: cycles of sleep, feeds and diapers, longer
     * sleeps at night), its last nine days moved to end now (the sample's 14:32 is now), without what would be to come.
     */
    private fun logWeek(graph: CoreGraph) {
        val now = graph.clock.now()
        // The sample's "now" (14:32) becomes the phone's now, so the last logs are minutes old and the forecasts ahead.
        fun moved(millis: Long) = millis + now - SampleData.NOW_1432
        val entries = SampleData.history(days = 7).map { e -> e.copy(startMillis = moved(e.startMillis), endMillis = e.endMillis?.let(::moved)) }
            .filter { it.startMillis < now && (it.endMillis ?: 0) < now }
        runBlocking { entries.forEach { graph.repository.add(it) } }
        println("live: logged ${entries.size} entries of a sample week")
    }

    /**
     * Logs what a scenario's Given names before the app starts, from the window's Logs box: entries split by `;`, each
     * a kind (`food`, `breast`, `bottle`, `feed` for just the time, `pee`, `poop`, `pee+poop`, `sleep`) and when: `4d
     * 08:00` (four days ago at 8:00, `0d` today), `08:00` (today), `2h58m`, `1h` or `15m` (that long ago) or `now`; a
     * sleep from one to another, `sleep 1d 13:00 to 1d 14:00`, or `sleep 20m to now` for one still running. What it
     * logged, or could not read, goes to logs.txt, which the window shows.
     */
    private fun logGiven(graph: CoreGraph, text: String) {
        val now = graph.clock.now()
        val zone = ZoneId.systemDefault()
        val today = Instant.ofEpochMilli(now).atZone(zone).toLocalDate()
        fun at(time: String): Long? {
            val t = time.trim()
            if (t == "now") return now
            Regex("""(?:(\d+)d\s+)?(\d{1,2}):(\d{2})""").matchEntire(t)?.let { m ->
                val day = today.minusDays(m.groupValues[1].ifEmpty { "0" }.toLong())
                val (h, min) = m.groupValues[2].toInt() to m.groupValues[3].toInt()
                return if (h > 23 || min > 59) null else day.atTime(h, min).atZone(zone).toInstant().toEpochMilli()
            }
            Regex("""(?:(\d+)h)?\s*(?:(\d+)m)?""").matchEntire(t)?.takeIf { t.isNotEmpty() }?.let { m ->
                return now - (m.groupValues[1].ifEmpty { "0" }.toLong() * 60 + m.groupValues[2].ifEmpty { "0" }.toLong()) * 60_000
            }
            return null
        }
        val shown = DateTimeFormatter.ofPattern("EEE d MMM HH:mm", Locale.US).withZone(zone)
        val logged = mutableListOf<String>()
        val unread = mutableListOf<String>()
        val entries = mutableListOf<Pair<Entry, String>>()
        for (part in text.split(';').map { it.trim().lowercase() }.filter { it.isNotEmpty() }) {
            val m = Regex("""(food|breast|bottle|feed|pee\+poop|poop\+pee|pee|poop|sleep)\s+(.+?)(?:\s+to\s+(.+))?""").matchEntire(part)
            val kind = m?.groupValues?.get(1)
            val start = m?.let { at(it.groupValues[2]) }
            val until = m?.groupValues?.get(3).orEmpty()
            val end = if (until.isEmpty() || until == "now") null else at(until)
            val fine = start != null && start <= now && (kind == "sleep") == until.isNotEmpty() &&
                (until.isEmpty() || until == "now" || (end != null && end in (start + 1)..now))
            if (!fine) { unread += part; continue }
            val entry = when (kind) {
                "food" -> Entry.feed(FeedType.FOOD, start!!)
                "breast" -> Entry.breastfeed(start!!, BreastSide.LEFT_THEN_RIGHT)
                "bottle" -> Entry.feed(FeedType.BOTTLE, start!!)
                "feed" -> Entry.feed(null, start!!)
                "pee" -> Entry.diaper(start!!, pee = true, poop = false)
                "poop" -> Entry.diaper(start!!, pee = false, poop = true)
                "sleep" -> Entry.sleep(start!!, end)
                else -> Entry.diaper(start!!, pee = true, poop = true)
            }
            entries += entry to "$kind ${shown.format(Instant.ofEpochMilli(start!!))}" +
                if (kind != "sleep") "" else end?.let { " to " + shown.format(Instant.ofEpochMilli(it)) } ?: ", still running"
        }
        // One by one, as the app would take them: what it refuses (a sleep overlapping another) is said, not logged.
        val refused = mutableListOf<String>()
        runBlocking {
            for ((entry, said) in entries) {
                runCatching { graph.repository.add(entry) }
                    .onSuccess { logged += said }
                    .onFailure { refused += "$said (${it.message?.replace(Regex(" [0-9a-f]{8}-[0-9a-f-]{27}"), "")?.take(80) ?: it.javaClass.simpleName})" }
            }
        }
        File(dir, "logs.txt").writeText(
            (if (unread.isEmpty()) "" else "Not understood, not logged: " + unread.joinToString("; ") { "\"$it\"" } + "\n") +
                (if (refused.isEmpty()) "" else "The app refused, not logged: " + refused.joinToString("; ") + "\n") +
                "Logged (now ${shown.format(Instant.ofEpochMilli(now))}): " + logged.joinToString("; ").ifEmpty { "nothing" },
        )
        println("live: logged ${logged.size} given entries")
    }

    /**
     * Forgets the app's DataStores (its settings among them). They are one per process, and every install here runs in
     * this one, so the next install would read the last one's settings (its baby's name) from memory.
     */
    private fun forgetDataStores() {
        for (field in Class.forName("com.ffmathy.pooparazzi.core.CoreKt").declaredFields) {
            if (!field.name.endsWith("\$delegate")) continue
            field.isAccessible = true
            val delegate = field.get(null) ?: continue
            delegate.javaClass.declaredFields.firstOrNull { it.name == "INSTANCE" }?.apply { isAccessible = true; set(delegate, null) }
        }
    }

    /** What failed, in live.dir's problems.txt (the window doesn't show it; Gradle keeps the run's own output to its end). */
    private fun problem(what: String, e: Throwable) {
        File(dir, "problems.txt").appendText("$what: ${e.stackTraceToString().lines().filter { !it.trim().startsWith("at org.junit") && !it.trim().startsWith("at java.base") }.take(60).joinToString("\n")}\n\n")
    }

    /** The phone's time each action lets go by with the step clock, or null on real time. */
    private fun stepMillis(): Long? = System.getProperty("live.clock")?.toLongOrNull()

    /** status.txt in live.dir, for the window: the phone's region and its clock. */
    private fun writeStatus() {
        val week = if (System.getProperty("live.week") == "yes") " week" else ""
        val backup = if (System.getProperty("live.backup") == "on") " backup" else ""
        File(dir, "status.txt").writeText("${System.getProperty("live.locale") ?: "en-US"} ${System.getProperty("live.clock") ?: "real"}$week$backup")
    }

    /**
     * Lets [millis] of the phone's time go by, and runs what is due, for at most a fifth of a second of real time (five
     * seconds for a step of the step clock).
     * Robolectric's own idle runs until nothing is due, which never happens while a popup (a dropdown menu) is open:
     * its window keeps posting work for the same instant.
     */
    private fun idle(millis: Long, step: Boolean = false) {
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
        val roots = if (system.covering) listOf(system.view) else rootViews().reversed()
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
        // A finger put down at the very top of the screen pulls the shade down, as on a phone, when it is dragged.
        val edge = 12 * app().resources.displayMetrics.density
        when (parts[0]) {
            "down" -> {
                fingerDown = true
                pulling = numbers[1] < edge
                if (!pulling) { downTime = SystemClock.uptimeMillis(); touch(MotionEvent.ACTION_DOWN, numbers[0], numbers[1]) }
            }
            "move" -> if (!pulling) touch(MotionEvent.ACTION_MOVE, numbers[0], numbers[1])
            "up" -> {
                fingerDown = false
                if (pulling) { pulling = false; if (numbers[1] > edge * 4) system.pullShade() } else touch(MotionEvent.ACTION_UP, numbers[0], numbers[1])
            }
            "scroll" -> swipe(numbers[0], numbers[1], numbers[2])
            // The system's Back closes its own screen first (the shade, a prompt), else the app has it.
            "back" -> if (!system.back()) key(KeyEvent.KEYCODE_BACK)
            "home" -> system.home()
            "shade" -> system.pullShade()
            "key" -> key(KeyEvent.keyCodeFromString(if (args.startsWith("KEYCODE_")) args else "KEYCODE_$args"))
            // A step of the clock with nothing touched (the window's Wait one step).
            "wait" -> Unit
            "text" -> KeyCharacterMap.load(KeyCharacterMap.VIRTUAL_KEYBOARD).getEvents(args.toCharArray())?.forEach { inject(it) }
            else -> System.err.println("live: unknown command $command")
        }
    }

    private fun app(): android.app.Application = ApplicationProvider.getApplicationContext()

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

    private fun key(code: Int) {
        val now = SystemClock.uptimeMillis()
        inject(KeyEvent(now, now, KeyEvent.ACTION_DOWN, code, 0))
        inject(KeyEvent(now, now, KeyEvent.ACTION_UP, code, 0))
    }

    /** As the system delivers it: to the window on top where it lands (a sheet, a dialog), or the focused one for a key. */
    private fun inject(event: android.view.InputEvent) {
        InstrumentationRegistry.getInstrumentation().uiAutomation.injectInputEvent(event, true)
    }

    companion object {
        private const val TOUCH_MILLIS = 20L
        private const val FRAME_MILLIS = 16L

        /** Each run is a fresh install; a `reset` ends one and the next begins. */
        @JvmStatic
        @ParameterizedRobolectricTestRunner.Parameters(name = "install {0}")
        fun installs(): List<Array<Any>> = (1..1000).map { arrayOf<Any>(it) }

        /**
         * The commands from the window, kept outside Robolectric's sandbox (in the system properties) so that they and
         * the socket outlive each install.
         */
        @Suppress("UNCHECKED_CAST")
        private fun commands(): ConcurrentLinkedQueue<String> =
            System.getProperties().computeIfAbsent("live.commands") { ConcurrentLinkedQueue<String>() } as ConcurrentLinkedQueue<String>

        /** Listens once on live.port: each line from a window that connects becomes a command. */
        private fun listen() {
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
            }.apply { isDaemon = true; name = "live phone commands" }.start()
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
