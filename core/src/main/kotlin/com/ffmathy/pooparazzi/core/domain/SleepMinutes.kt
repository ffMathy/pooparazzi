package com.ffmathy.pooparazzi.core.domain

import com.ffmathy.pooparazzi.core.model.Entry
import com.ffmathy.pooparazzi.core.model.EntryKind

private const val MINUTE_MILLIS = 60_000L

/**
 * The clock minutes asleep in [entries] up to [now], as half-open ranges of minute numbers (epoch ms / 60 000),
 * oldest first and never overlapping. Sleeps that overlap (two devices that each logged one, merged by sync, which
 * does not refuse them) are joined, so a minute is asleep once however many sleeps cover it: a day can never hold
 * more sleep than it is long. A single sleep gives exactly its [com.ffmathy.pooparazzi.core.model.clockMinutesBetween]
 * from start to end (a running one up to [now]). Deleted entries, non-sleeps and sleeps that start after [now] are
 * left out.
 */
internal fun sleepMinuteRanges(entries: Iterable<Entry>, now: Long): List<LongRange> {
    val ranges = entries.asSequence()
        .filter { it.kind == EntryKind.SLEEP && !it.deleted && it.startMillis <= now }
        .map { Math.floorDiv(it.startMillis, MINUTE_MILLIS) to Math.floorDiv(minOf(it.endMillis ?: now, now), MINUTE_MILLIS) }
        .filter { (from, to) -> to > from }
        .sortedBy { it.first }
        .toList()
    val merged = ArrayList<LongRange>()
    var current: Pair<Long, Long>? = null
    for ((start, end) in ranges) {
        current = when {
            current == null -> start to end
            start <= current.second -> current.first to maxOf(current.second, end)
            else -> {
                merged += current.first until current.second
                start to end
            }
        }
    }
    current?.let { merged += it.first until it.second }
    return merged
}

/** Minutes of [ranges] (from [sleepMinuteRanges]) inside [fromMillis, toMillis), counted as the clock shows them. */
internal fun sleepMinutesWithin(ranges: List<LongRange>, fromMillis: Long, toMillis: Long): Long {
    val from = Math.floorDiv(fromMillis, MINUTE_MILLIS)
    val to = Math.floorDiv(toMillis, MINUTE_MILLIS)
    var total = 0L
    for (range in ranges) {
        if (range.first >= to) break
        total += (minOf(range.last + 1, to) - maxOf(range.first, from)).coerceAtLeast(0L)
    }
    return total
}
