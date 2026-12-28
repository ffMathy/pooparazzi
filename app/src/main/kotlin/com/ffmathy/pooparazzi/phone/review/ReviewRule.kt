package com.ffmathy.pooparazzi.phone.review

import com.ffmathy.pooparazzi.core.ail.reviewprompt.reviewdue.LoggedEntry
import com.ffmathy.pooparazzi.core.ail.reviewprompt.reviewdue.ReviewMemory as GeneratedMemory
import com.ffmathy.pooparazzi.core.ail.reviewprompt.reviewdue.askLater
import com.ffmathy.pooparazzi.core.ail.reviewprompt.reviewdue.reviewDue
import com.ffmathy.pooparazzi.core.model.Entry
import java.time.Instant
import java.time.ZoneId

/**
 * What the phone remembers about the review prompt (DESIGN_SPEC §3.3.1, "Enjoying Pooparazzi?").
 *
 * @param firstSeenMillis when Home was first shown on this phone, or null before that.
 * @param done the parent chose "Rate on Google Play" or "Don't ask again": never asked again.
 * @param timesAsked how many times the parent answered "Not now" (or dismissed the dialog).
 * @param askAgainAtMillis after "Not now", not before this time.
 */
data class ReviewMemory(
    val firstSeenMillis: Long? = null,
    val done: Boolean = false,
    val timesAsked: Int = 0,
    val askAgainAtMillis: Long = 0L,
)

/**
 * When to ask for a review: only once the app is in real use. Pure Kotlin, unit-tested without Android.
 *
 * Asks when all of these hold:
 * - the parent has not rated or said "Don't ask again", and has said "Not now" fewer than [MAX_ASKS] times, the last
 *   time at least [ASK_AGAIN_DAYS] days ago;
 * - Home was first seen at least [MIN_DAYS] days ago;
 * - since then (counting entries backdated to the day before), at least [MIN_ENTRIES] entries are in the log, logged on
 *   at least [MIN_LOG_DAYS] different days. Entries from an import or a restored backup, older than that, do not count.
 */
object ReviewRule {
    const val MIN_DAYS = com.ffmathy.pooparazzi.core.ail.reviewprompt.reviewdue.MIN_DAYS
    const val MIN_ENTRIES = com.ffmathy.pooparazzi.core.ail.reviewprompt.reviewdue.MIN_ENTRIES
    const val MIN_LOG_DAYS = com.ffmathy.pooparazzi.core.ail.reviewprompt.reviewdue.MIN_LOG_DAYS
    const val ASK_AGAIN_DAYS = com.ffmathy.pooparazzi.core.ail.reviewprompt.reviewdue.ASK_AGAIN_DAYS
    const val MAX_ASKS = com.ffmathy.pooparazzi.core.ail.reviewprompt.reviewdue.MAX_ASKS

    /** The rule itself is the spec's ReviewDue (ail/review-prompt/review-due), generated into core and checked there. */
    fun shouldAsk(memory: ReviewMemory, entries: List<Entry>, now: Long, zone: ZoneId): Boolean =
        reviewDue(
            memory.generated(),
            entries.map { LoggedEntry(it.startMillis, Instant.ofEpochMilli(it.startMillis).atZone(zone).toLocalDate().toEpochDay().toInt(), it.deleted) },
            now,
        )

    /** The memory after "Not now": asked once more at most, [ASK_AGAIN_DAYS] days later. */
    fun later(memory: ReviewMemory, now: Long): ReviewMemory =
        askLater(memory.generated(), now).let { memory.copy(timesAsked = it.timesAsked, askAgainAtMillis = it.askAgainAt) }

    private fun ReviewMemory.generated() = GeneratedMemory(firstSeenMillis, done, timesAsked, askAgainAtMillis)
}
