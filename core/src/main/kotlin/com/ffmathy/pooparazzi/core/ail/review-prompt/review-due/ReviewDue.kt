package com.ffmathy.pooparazzi.core.ail.reviewprompt.reviewdue

const val MIN_DAYS: Int = 3
const val MIN_ENTRIES: Int = 15
const val MIN_LOG_DAYS: Int = 3
const val ASK_AGAIN_DAYS: Int = 30
const val MAX_ASKS: Int = 2
const val DAY_MILLIS: Long = 86_400_000L

data class ReviewMemory(
    val firstSeen: Long?,
    val done: Boolean,
    val timesAsked: Int,
    val askAgainAt: Long,
)

data class LoggedEntry(
    val start: Long,
    val day: Int,
    val deleted: Boolean,
)

fun reviewDue(memory: ReviewMemory, entries: List<LoggedEntry>, now: Long): Boolean {
    val firstSeen = memory.firstSeen ?: return false
    if (memory.done) return false
    if (memory.timesAsked >= MAX_ASKS) return false
    if (now < memory.askAgainAt) return false
    if (now < firstSeen + MIN_DAYS * DAY_MILLIS) return false

    val counted = entries.filter { !it.deleted && it.start >= firstSeen - DAY_MILLIS && it.start <= now }
    return counted.size >= MIN_ENTRIES && counted.distinctBy { it.day }.size >= MIN_LOG_DAYS
}

fun askLater(memory: ReviewMemory, now: Long): ReviewMemory =
    memory.copy(
        timesAsked = memory.timesAsked + 1,
        askAgainAt = now + ASK_AGAIN_DAYS * DAY_MILLIS,
    )
