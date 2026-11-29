package com.ffmathy.pooparazzi.core.domain

import com.ffmathy.pooparazzi.core.model.Entry
import com.ffmathy.pooparazzi.core.model.isSleep

/**
 * The sleeps in [entries] that record a sleep another one already records, to be deleted: the same sleep logged on two
 * devices (or merged in twice) before the repository refused sleeps on top of each other. Sync and the backup still
 * merge such sleeps, and every one of them counted towards the day's sleep.
 *
 * Two sleeps of one baby are the same sleep when they share at least half of the longer one (a running sleep lasts
 * until [now]): a night logged 22:00–06:00 on the phone and 22:10–06:05 on the watch, but not a nap inside a sleep that
 * was forgotten and ran on for days, which is a mistake to fix by hand, not a copy.
 *
 * Of the copies of one sleep the first in this order is kept: an ended sleep before a running one (a copy left running
 * on the other device), then the earliest start, then the smallest id. The rule depends only on the entries, so every
 * device that runs it on the same log keeps the same sleep. Deleted entries and other kinds are ignored. The result
 * is oldest first.
 */
fun duplicateSleeps(entries: Iterable<Entry>, now: Long): List<Entry> =
    entries
        .filter { it.isSleep && !it.deleted }
        .groupBy { it.babyId }
        .values
        .flatMap { sleeps -> duplicatesOfOneBaby(sleeps, now) }
        .sortedWith(compareBy<Entry> { it.startMillis }.thenBy { it.id })

private fun duplicatesOfOneBaby(sleeps: List<Entry>, now: Long): List<Entry> {
    val kept = mutableListOf<Entry>()
    val copies = mutableListOf<Entry>()
    for (sleep in sleeps.sortedWith(KEEP_FIRST)) {
        if (kept.any { sameSleep(it, sleep, now) }) copies += sleep else kept += sleep
    }
    return copies
}

/** Whether [a] and [b] share at least half of the longer of the two. */
private fun sameSleep(a: Entry, b: Entry, now: Long): Boolean {
    val aEnd = endOf(a, now)
    val bEnd = endOf(b, now)
    val shared = minOf(aEnd, bEnd) - maxOf(a.startMillis, b.startMillis)
    val longer = maxOf(aEnd - a.startMillis, bEnd - b.startMillis)
    return shared > 0 && shared * 2 >= longer
}

private fun endOf(sleep: Entry, now: Long): Long = maxOf(sleep.endMillis ?: now, sleep.startMillis)

/** The copy that is kept comes first: ended before running, then the earliest start, then the smallest id. */
private val KEEP_FIRST: Comparator<Entry> =
    compareBy<Entry> { it.endMillis == null }.thenBy { it.startMillis }.thenBy { it.id }
