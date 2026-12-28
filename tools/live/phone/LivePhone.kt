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
import com.ffmathy.pooparazzi.core.sync.DataLayerOverride
import com.ffmathy.pooparazzi.core.data.Clock
import com.ffmathy.pooparazzi.core.data.ClockOverride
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
 * scripts/ail/run-live.sh), as a [LiveDevice]. It is a test only to run on the test classpath: Gradle runs it when
 * asked (-Plive.dir, which scripts/ail/run-live.sh passes), never with the other tests. The app's log goes to
 * logcat.txt.
 *
 * Its `reset [language-REGION] [week] [backup] [logs <logs>]` is a fresh install (the app's data gone, the app started
 * again, as each run of this test is a new install, on a phone in that region; with `week`, with the last nine days of
 * the sample history logged; with `backup`, the build with a backup on the Firebase emulators; with `logs`, with those
 * logged, as [logGiven] reads them). Around the app it shows the phone's own screens ([SystemUi]): `home` (the home
 * screen, with the widgets and Mail), `shade` (or a finger dragged down from the top edge), the permission prompt and
 * the notification settings. It shares a Data Layer with the live watch ([LinkedDataLayer]), when one runs.
 */
@RunWith(ParameterizedRobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w390dp-h844dp-night-hdpi", shadows = [NoMagnifier::class])
class LivePhone(@Suppress("unused") private val install: Int) : LiveDevice() {
    private lateinit var system: SystemUi
    private var link: LinkedDataLayer? = null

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
        begin()
        IdlingPolicies.setMasterPolicyTimeout(1, TimeUnit.DAYS)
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
                // The install is up, and the time it started at, for what waits on it (scripts/ail/clock.sh).
                File(dir, "installed").writeText(
                    java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
                        .format(Instant.ofEpochMilli(System.currentTimeMillis() + offset).atZone(ZoneId.systemDefault())) + "\n",
                )
                try {
                    loop()
                } catch (e: Throwable) {
                    problem("the install", e)
                    throw e
                }
            } finally {
                runCatching { system.closeApp() }
            }
        } finally {
            // As the app's tests do between installs.
            Core.reset()
            AppAccounts.reset()
            forgetDataStores()
        }
        if (File(dir, "stop").exists()) Runtime.getRuntime().halt(0)
    }

    /**
     * Builds the app's core again as PooparazziApp did, with a clock that follows the phone's own (its uptime from
     * now on, from the wall clock's time now) in place of the wall clock, which Robolectric leaves alone: else the
     * times the app writes (a log's stamp, the 5 s in which a repeat is refused) would run on while the step clock
     * holds the phone's time still.
     */
    private fun phoneClock(): CoreGraph {
        val app = ApplicationProvider.getApplicationContext<android.app.Application>()
        val real = System.currentTimeMillis()
        // `at 02:46` in the Logs box: the phone's clock starts at that time today, else at the wall clock's.
        val wall = startAt(real) ?: real
        offset = wall - real
        val uptime = SystemClock.uptimeMillis()
        val clock = Clock { wall + SystemClock.uptimeMillis() - uptime }
        // The shade and the lock screen show this time too, not the wall clock's (SystemUi).
        ClockOverride.instance = clock
        // The app's start set its accounts up before this install's backend was chosen ([backend]): again, for it.
        AppAccounts.reset()
        val backend = AppAccounts.init(app)
        Core.reset()
        // Joined to the live watch, when one runs: a new install of the phone starts the watch again too, both with
        // nothing logged (the watch's install ends when it sees new-install change).
        link = LinkedDataLayer.root()?.let { root ->
            LinkedDataLayer(root, "phone", "watch").apply {
                forget("phone")
                forget("watch")
                apart = false
                // The watch's clock follows the phone's (UptimeClock): set it before the watch starts again.
                File(root, "clock-offset").writeText(offset.toString())
                File(root, "new-install").writeText(System.currentTimeMillis().toString())
            }
        }
        DataLayerOverride.instance = link
        val graph = Core.init(app, clock = clock, cloud = backend, migrate = true)
        AppAccounts.start(graph)
        graph.adoptBabiesFromEntries()
        SystemSurfaces.start(app, graph)
        return graph
    }

    /** How far the phone's time is ahead of the wall clock's: `at` at New, and every `pass` since. */
    private var offset = 0L

    /**
     * The time New starts the phone's clock at, from the Logs box's `at`: `at 02:46` (today at 2:46 AM), `at sun 02:46`
     * (the last Sunday, today if it is one), `at 2026-12-24 02:46`; null without one. What the logs give (`4d 08:00`,
     * `2h58m`) counts back from it.
     */
    private fun startAt(real: Long): Long? {
        unreadAt = null
        val at = System.getProperty("live.logs").orEmpty().split(';').map { it.trim().lowercase() }.firstOrNull { it.startsWith("at ") } ?: return null
        val zone = ZoneId.systemDefault()
        val today = Instant.ofEpochMilli(real).atZone(zone).toLocalDate()
        val m = Regex("""at\s+(?:(\d{4}-\d{2}-\d{2})|(mon|tue|wed|thu|fri|sat|sun)[a-z]*)?\s*(\d{1,2}):(\d{2})""").matchEntire(at)
            ?.takeIf { it.groupValues[3].toInt() <= 23 && it.groupValues[4].toInt() <= 59 }
        // Not understood: the phone starts on the wall clock's time, and the window says so (logGiven).
        unreadAt = if (m == null) at else null
        if (m == null) return null
        val day = when {
            m.groupValues[1].isNotEmpty() -> java.time.LocalDate.parse(m.groupValues[1])
            m.groupValues[2].isNotEmpty() -> {
                val wanted = listOf("mon", "tue", "wed", "thu", "fri", "sat", "sun").indexOf(m.groupValues[2]) + 1
                today.minusDays(((today.dayOfWeek.value - wanted + 7) % 7).toLong())
            }
            else -> today
        }
        return day.atTime(m.groupValues[3].toInt(), m.groupValues[4].toInt()).atZone(zone).toInstant().toEpochMilli()
    }

    /** An `at` that [startAt] could not read, for logs.txt to say. */
    private var unreadAt: String? = null

    /** A `pass`: the phone's time went ahead at once, and the watch's goes with it. */
    override fun passed(millis: Long) {
        offset += millis
        LinkedDataLayer.root()?.let { File(it, "clock-offset").writeText(offset.toString()) }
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
     * logged, or could not read, goes to logs.txt, which the window shows. An `at 02:46` among them sets the time New
     * starts the phone's clock at ([startAt]), and the others count back from it.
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
        val unread = listOfNotNull(unreadAt).toMutableList()
        val entries = mutableListOf<Pair<Entry, String>>()
        // `at …` set the phone's clock ([startAt]); it logs nothing.
        for (part in text.split(';').map { it.trim().lowercase() }.filter { it.isNotEmpty() && !it.startsWith("at ") }) {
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

    /** status.txt in live.dir, for the window: the phone's region and its clock. */
    override fun writeStatus() {
        val week = if (System.getProperty("live.week") == "yes") " week" else ""
        val backup = if (System.getProperty("live.backup") == "on") " backup" else ""
        File(dir, "status.txt").writeText("${System.getProperty("live.locale") ?: "en-US"} ${System.getProperty("live.clock") ?: "real"}$week$backup")
    }


    override fun act(command: String) {
        val words = command.trim().split(" ")
        val numbers by lazy { words.drop(1).mapNotNull { it.toFloatOrNull() } }
        // A finger put down at the very top of the screen pulls the shade down, as on a phone, when it is dragged.
        val edge = 12 * app().resources.displayMetrics.density
        when (words[0]) {
            "down" -> { pulling = numbers[1] < edge; if (pulling) fingerDown = true else super.act(command) }
            "move" -> if (!pulling) super.act(command)
            "up" -> if (pulling) { pulling = false; fingerDown = false; if (numbers[1] > edge * 4) system.pullShade() } else super.act(command)
            // The system's Back closes its own screen first (the shade, a prompt), else the app has it.
            "back" -> if (!system.back()) super.act(command)
            "home" -> system.home()
            "shade" -> system.pullShade()
            else -> super.act(command)
        }
    }

    override fun afterAct() = system.tick()

    override fun everyTurn() {
        link?.beat()
        link?.deliver()
        system.tick()
        system.runDue(force = passing)
        system.refresh(fingerDown)
    }

    override fun covering(): View? = system.view.takeIf { system.covering }

    /** `time 2026-12-24 02:46`: the same install as before (language, backup), new, with its clock starting then. */
    override fun startAt(time: String): Boolean {
        if (time.isEmpty()) return false
        System.setProperty("live.logs", "at $time")
        System.clearProperty("live.week")
        return true
    }

    override fun reset(command: String) {
        val head = command.substringBefore(" logs ").trim().split(" ")
        head.getOrNull(1)?.let { System.setProperty("live.locale", it) }
        // `reset en-US week`: with the last week and a bit of logs, for what needs days of them.
        if ("week" in head.drop(2)) System.setProperty("live.week", "yes") else System.clearProperty("live.week")
        // `reset en-US backup`: the build with a backup, on the Firebase emulators.
        if ("backup" in head.drop(2)) System.setProperty("live.backup", "on") else System.clearProperty("live.backup")
        // `reset en-US logs food 1d 08:00; …`: with the logs a scenario's Given names.
        val logs = command.substringAfter(" logs ", "").trim()
        if (logs.isNotEmpty()) System.setProperty("live.logs", logs) else System.clearProperty("live.logs")
    }

    private fun app(): android.app.Application = ApplicationProvider.getApplicationContext()

    companion object {
        /** Each run is a fresh install; a `reset` ends one and the next begins. */
        @JvmStatic
        @ParameterizedRobolectricTestRunner.Parameters(name = "install {0}")
        fun installs(): List<Array<Any>> = (1..1000).map { arrayOf<Any>(it) }
    }
}
