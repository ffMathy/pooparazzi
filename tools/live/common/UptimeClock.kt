package com.ffmathy.pooparazzi.live

import android.os.SystemClock
import com.ffmathy.pooparazzi.core.data.Clock
import java.io.File

/**
 * The app's time on a live device: the wall clock's time when an install begins, moved on by the device's own uptime
 * from then. Robolectric moves the uptime only as the looper runs, so the app's time and what it waits for
 * (a minute's tick, a guard's two seconds) agree, and with the step clock both stand still between actions.
 * A new install starts Robolectric's uptime again: the clock sees it go back and takes the wall clock's time anew.
 *
 * With a [shared] file (the live watch's: the link's clock-offset, which the live phone writes), its time is the
 * phone's: the wall clock's moved by what the file holds (how far the phone's time was set ahead of the wall clock's
 * at New, `at 02:46`, and every `pass` since), and it jumps with the phone's when the file changes.
 */
class UptimeClock(private val shared: File? = null) : Clock {
    private var wall = 0L
    private var start = 0L
    private var last = -1L
    private var offset = 0L
    private var checked = 0L

    /** Takes the wall clock's time anew, as a new install begins (the live phone does the same for each of its own). */
    @Synchronized
    fun restart() {
        last = -1L
    }

    @Synchronized
    override fun now(): Long {
        val uptime = SystemClock.uptimeMillis()
        if (last < 0 || uptime < last) {
            offset = read()
            wall = System.currentTimeMillis() + offset
            start = uptime
        } else if (shared != null && System.nanoTime() - checked > 500_000_000) {
            // The phone's time jumped (a `pass`): the watch's jumps with it.
            val now = read()
            wall += now - offset
            offset = now
        }
        last = uptime
        return wall + uptime - start
    }

    private fun read(): Long {
        checked = System.nanoTime()
        return shared?.takeIf { it.exists() }?.readText()?.trim()?.toLongOrNull() ?: 0L
    }
}
