package com.ffmathy.pooparazzi.live

import android.Manifest
import android.app.Application
import android.view.InputDevice
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.IdlingPolicies
import com.ffmathy.pooparazzi.core.Core
import com.ffmathy.pooparazzi.core.data.ClockOverride
import com.ffmathy.pooparazzi.core.sync.DataLayerOverride
import com.ffmathy.pooparazzi.wear.MainActivity
import java.io.File
import java.util.concurrent.TimeUnit
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.ParameterizedRobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import org.robolectric.shadows.ShadowChoreographer

/**
 * The watch app, live: the real app (WearApp and MainActivity) on a 227 dp round watch on Robolectric, as the watch
 * app's tests run it, kept running for a person or an agent to use through its window (scripts/ail/live/WatchViewer.java,
 * started with the live phone by scripts/ail/run-live.sh), as a [LiveDevice]. Gradle runs it only when asked
 * (-Plive.dir).
 *
 * It is joined to the live phone through a shared Data Layer ([LinkedDataLayer]): what one logs reaches the other as
 * through Play Services. Its own commands: `rotary <steps>` turns the crown (clockwise for a positive number), `face`
 * shows the watch face (the time, the app's complications and its Ongoing Activity), `tile` the app's tile
 * ([WatchSystemUi]). `reset` is a new install of the watch; a new install of the phone starts the watch again too.
 */
@RunWith(ParameterizedRobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w227dp-h227dp-round-watch-xhdpi", shadows = [NoMagnifier::class])
class LiveWatch(@Suppress("unused") private val install: Int) : LiveDevice() {
    private lateinit var system: WatchSystemUi
    private var link: LinkedDataLayer? = null

    /** When the phone last began a new install, as this install began: a later one starts the watch again. */
    private var phoneInstall = 0L

    @Test
    fun run() {
        assumeTrue("run by scripts/ail/run-live.sh", System.getProperty("live.dir").orEmpty().isNotBlank())
        if (File(dir, "stop").exists()) Runtime.getRuntime().halt(0)
        begin()
        IdlingPolicies.setMasterPolicyTimeout(1, TimeUnit.DAYS)
        val root = LinkedDataLayer.root()
        // The app (WearApp) builds its core before this runs, so its Data Layer has to be the link's before the app
        // starts: the first install sets it and ends at once; every later one starts with it.
        if (root != null && DataLayerOverride.instance == null) {
            DataLayerOverride.instance = LinkedDataLayer(root, "watch", "phone")
            // The app's time follows the watch's own, as the live phone's does (LivePhone.phoneClock).
            ClockOverride.instance = UptimeClock(File(root, "clock-offset"))
            Core.reset()
            forgetDataStores()
            return
        }
        link = DataLayerOverride.instance as? LinkedDataLayer
        (ClockOverride.instance as? UptimeClock)?.restart()
        phoneInstall = root?.let { File(it, "new-install").lastModified() } ?: 0L
        val app = ApplicationProvider.getApplicationContext<Application>()
        // As a parent allows it when the first sleep asks (the watch's tests do the same).
        shadowOf(app).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
        writeStatus()
        try {
            system = WatchSystemUi(app, ::problem)
            system.start(ActivityScenario.launch(MainActivity::class.java))
            try {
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
            Core.reset()
            forgetDataStores()
        }
        if (File(dir, "stop").exists()) Runtime.getRuntime().halt(0)
    }

    override fun act(command: String) {
        val words = command.trim().split(" ")
        when (words[0]) {
            "rotary" -> rotary(words.getOrNull(1)?.toFloatOrNull() ?: 1f)
            "back" -> if (!system.back()) super.act(command)
            "face" -> system.face()
            "apart" -> { link?.apart = words.getOrNull(1) == "on"; writeStatus() }
            "tile" -> system.tile()
            else -> super.act(command)
        }
    }

    override fun afterAct() = system.tick()

    override fun everyTurn() {
        link?.beat()
        link?.deliver()
        system.tick()
        system.runDue()
        system.refresh(fingerDown)
        // A new install of the phone: the watch starts again too, with nothing logged.
        val root = LinkedDataLayer.root() ?: return
        if (File(root, "new-install").lastModified() > phoneInstall) {
            phoneInstall = File(root, "new-install").lastModified()
            commands().add("reset")
        }
    }

    override fun covering(): View? = system.view.takeIf { system.covering }

    /** A new install of the watch: what it put in the Data Layer goes with it (the phone's stays). */
    override fun reset(command: String) {
        link?.forget("watch")
    }

    override fun writeStatus() {
        File(dir, "status.txt").writeText("watch ${System.getProperty("live.clock") ?: "real"}" + if (link?.apart == true) " apart" else "")
    }

    /**
     * The crown turned by [steps] detents, as the watch reports it: a rotary encoder's scroll to the focused window,
     * of 18 dp a detent (the app's Time screen counts a step per 18 dp, as the watch's tests turn it).
     */
    private fun rotary(steps: Float) {
        val view = system.view.takeIf { system.covering } ?: system.appRoot() ?: return
        val factor = ViewConfiguration.get(view.context).scaledVerticalScrollFactor
        val pixels = steps * CROWN_STEP_DP * view.resources.displayMetrics.density
        val coords = MotionEvent.PointerCoords().apply { setAxisValue(MotionEvent.AXIS_SCROLL, -pixels / factor) }
        val pointer = MotionEvent.PointerProperties().apply { id = 0; toolType = MotionEvent.TOOL_TYPE_UNKNOWN }
        val now = android.os.SystemClock.uptimeMillis()
        val event = MotionEvent.obtain(now, now, MotionEvent.ACTION_SCROLL, 1, arrayOf(pointer), arrayOf(coords), 0, 0, 1f, 1f, 0, 0, InputDevice.SOURCE_ROTARY_ENCODER, 0)
        view.dispatchGenericMotionEvent(event)
        event.recycle()
    }

    companion object {
        private const val CROWN_STEP_DP = 18f

        /** Each run is a fresh install; a `reset` ends one and the next begins. */
        @JvmStatic
        @ParameterizedRobolectricTestRunner.Parameters(name = "install {0}")
        fun installs(): List<Array<Any>> = (1..1000).map { arrayOf<Any>(it) }
    }
}
