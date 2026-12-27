package com.ffmathy.pooparazzi.core.ail.timing.timeshift

const val MAX_SHIFT_MINUTES: Int = 720

private const val MINUTE_MILLIS: Long = 60_000L

enum class ShiftKind { FEED, DIAPER, SLEEP_START, WAKE_UP }

data class SleepSpan(val start: Long, val end: Long?)

data class ShiftLimits(val minOffset: Int, val maxOffset: Int)

fun shiftLimits(
    kind: ShiftKind,
    base: Long,
    now: Long,
    sleep: SleepSpan?,
    otherSleeps: List<SleepSpan>,
): ShiftLimits {
    var earliest = base - MAX_SHIFT_MINUTES * MINUTE_MILLIS
    var latest = now

    when (kind) {
        ShiftKind.FEED, ShiftKind.DIAPER -> Unit
        ShiftKind.SLEEP_START -> {
            val previousEnd = otherSleeps.filter { it.start < base }.mapNotNull { it.end }.maxOrNull()
            if (previousEnd != null) earliest = maxOf(earliest, previousEnd)
            val end = sleep?.end
            if (end != null) latest = minOf(latest, end - MINUTE_MILLIS)
        }
        ShiftKind.WAKE_UP -> if (sleep != null) {
            earliest = maxOf(earliest, sleep.start + MINUTE_MILLIS)
            val nextStart = otherSleeps.map { it.start }.filter { it >= sleep.start }.minOrNull()
            if (nextStart != null) latest = minOf(latest, nextStart)
        }
    }

    val max = MAX_SHIFT_MINUTES.toLong()
    // Negating the floored distance back rounds the earliest offset up, towards later.
    val minOffset = -(base - earliest).floorDiv(MINUTE_MILLIS)
    val maxOffset = (latest - base).floorDiv(MINUTE_MILLIS)
    return ShiftLimits(
        minOffset = minOffset.coerceIn(-max, 0L).toInt(),
        maxOffset = maxOffset.coerceIn(0L, max).toInt(),
    )
}
