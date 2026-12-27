package com.ffmathy.pooparazzi.core.data

/** Source of "now" in epoch milliseconds. Inject it everywhere so tests and screenshots can fix time. */
fun interface Clock {
    fun now(): Long
}

/** The wall clock ([System.currentTimeMillis]). */
object SystemClock : Clock {
    override fun now(): Long = System.currentTimeMillis()
}

/**
 * The clock Core takes when the app passes none, in place of [SystemClock], when set before Core starts: the live
 * watch's (tools/live), which follows the device's own uptime so the app's time moves with the frames it draws.
 * Null in the apps.
 */
object ClockOverride {
    @Volatile
    var instance: Clock? = null
}

/** A clock that stands still until moved; for tests, previews and screenshots. */
class FixedClock(nowMillis: Long) : Clock {
    @Volatile
    var nowMillis: Long = nowMillis
        private set

    override fun now(): Long = nowMillis

    fun set(nowMillis: Long) {
        this.nowMillis = nowMillis
    }

    fun advanceBy(millis: Long) {
        nowMillis += millis
    }
}
