package com.ffmathy.pooparazzi.live

import android.os.SystemClock
import com.ffmathy.pooparazzi.core.data.Clock

/**
 * The app's time on a live device: the wall clock's time when an install begins, moved on by the device's own uptime
 * from then. Robolectric moves the uptime only as the looper runs, so the app's time and what it waits for
 * (a minute's tick, a guard's two seconds) agree, and with the step clock both stand still between actions.
 * A new install starts Robolectric's uptime again: the clock sees it go back and takes the wall clock's time anew.
 */
class UptimeClock : Clock {
    private var wall = 0L
    private var start = 0L
    private var last = -1L

    /** Takes the wall clock's time anew, as a new install begins (the live phone does the same for each of its own). */
    @Synchronized
    fun restart() {
        last = -1L
    }

    @Synchronized
    override fun now(): Long {
        val uptime = SystemClock.uptimeMillis()
        if (last < 0 || uptime < last) {
            wall = System.currentTimeMillis()
            start = uptime
        }
        last = uptime
        return wall + uptime - start
    }
}
