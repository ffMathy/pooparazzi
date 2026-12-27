// ail-derived-from: ReviewDue@6038908905cd443e
package com.ffmathy.pooparazzi.core.ail.reviewprompt.reviewdue

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// The JVM allows none of . ; [ ] / < > : \ in a method name, so each test is named after its
// example's number and what sets it apart, instead of the example's full text.
class ReviewDueTest {

    private fun logged(start: Long, day: Int, deleted: Boolean = false) =
        LoggedEntry(start = start, day = day, deleted = deleted)

    @Test
    fun `example 1 - reviewDue, firstSeen nothing, no entries, is false`() {
        val memory = ReviewMemory(firstSeen = null, done = false, timesAsked = 0, askAgainAt = 0L)

        assertFalse(reviewDue(memory, emptyList(), 1000000000L))
    }

    @Test
    fun `example 2 - reviewDue, 15 entries on 3 days, now 259200000, is true`() {
        val memory = ReviewMemory(firstSeen = 0L, done = false, timesAsked = 0, askAgainAt = 0L)
        val entries = listOf(
            logged(3600000L, 0),
            logged(7200000L, 0),
            logged(10800000L, 0),
            logged(14400000L, 0),
            logged(18000000L, 0),
            logged(90000000L, 1),
            logged(93600000L, 1),
            logged(97200000L, 1),
            logged(100800000L, 1),
            logged(104400000L, 1),
            logged(176400000L, 2),
            logged(180000000L, 2),
            logged(183600000L, 2),
            logged(187200000L, 2),
            logged(190800000L, 2),
        )

        assertTrue(reviewDue(memory, entries, 259200000L))
    }

    @Test
    fun `example 3 - reviewDue, 15 entries on 3 days, now 259199999, is false`() {
        val memory = ReviewMemory(firstSeen = 0L, done = false, timesAsked = 0, askAgainAt = 0L)
        val entries = listOf(
            logged(3600000L, 0),
            logged(7200000L, 0),
            logged(10800000L, 0),
            logged(14400000L, 0),
            logged(18000000L, 0),
            logged(90000000L, 1),
            logged(93600000L, 1),
            logged(97200000L, 1),
            logged(100800000L, 1),
            logged(104400000L, 1),
            logged(176400000L, 2),
            logged(180000000L, 2),
            logged(183600000L, 2),
            logged(187200000L, 2),
            logged(190800000L, 2),
        )

        assertFalse(reviewDue(memory, entries, 259199999L))
    }

    @Test
    fun `example 4 - reviewDue, one of the 15 entries deleted, is false`() {
        val memory = ReviewMemory(firstSeen = 0L, done = false, timesAsked = 0, askAgainAt = 0L)
        val entries = listOf(
            logged(3600000L, 0),
            logged(7200000L, 0),
            logged(10800000L, 0),
            logged(14400000L, 0),
            logged(18000000L, 0),
            logged(90000000L, 1),
            logged(93600000L, 1),
            logged(97200000L, 1),
            logged(100800000L, 1),
            logged(104400000L, 1),
            logged(176400000L, 2),
            logged(180000000L, 2),
            logged(183600000L, 2),
            logged(187200000L, 2),
            logged(190800000L, 2, deleted = true),
        )

        assertFalse(reviewDue(memory, entries, 259200000L))
    }

    @Test
    fun `example 5 - reviewDue, firstSeen 86400000, entries from the day before count, is true`() {
        val memory = ReviewMemory(firstSeen = 86400000L, done = false, timesAsked = 0, askAgainAt = 0L)
        val entries = listOf(
            logged(3600000L, 0),
            logged(7200000L, 0),
            logged(10800000L, 0),
            logged(14400000L, 0),
            logged(18000000L, 0),
            logged(90000000L, 1),
            logged(93600000L, 1),
            logged(97200000L, 1),
            logged(100800000L, 1),
            logged(104400000L, 1),
            logged(176400000L, 2),
            logged(180000000L, 2),
            logged(183600000L, 2),
            logged(187200000L, 2),
            logged(190800000L, 2),
        )

        assertTrue(reviewDue(memory, entries, 345600000L))
    }

    @Test
    fun `example 6 - reviewDue, firstSeen 90000001, an entry over a day older does not count, is false`() {
        val memory = ReviewMemory(firstSeen = 90000001L, done = false, timesAsked = 0, askAgainAt = 0L)
        val entries = listOf(
            logged(3600000L, 0),
            logged(7200000L, 0),
            logged(10800000L, 0),
            logged(14400000L, 0),
            logged(18000000L, 0),
            logged(90000000L, 1),
            logged(93600000L, 1),
            logged(97200000L, 1),
            logged(100800000L, 1),
            logged(104400000L, 1),
            logged(176400000L, 2),
            logged(180000000L, 2),
            logged(183600000L, 2),
            logged(187200000L, 2),
            logged(190800000L, 2),
        )

        assertFalse(reviewDue(memory, entries, 449600000L))
    }

    @Test
    fun `example 7 - reviewDue, 15 entries on only 2 days, is false`() {
        val memory = ReviewMemory(firstSeen = 0L, done = false, timesAsked = 0, askAgainAt = 0L)
        val entries = listOf(
            logged(3600000L, 0),
            logged(7200000L, 0),
            logged(10800000L, 0),
            logged(14400000L, 0),
            logged(18000000L, 0),
            logged(21600000L, 0),
            logged(25200000L, 0),
            logged(28800000L, 0),
            logged(90000000L, 1),
            logged(93600000L, 1),
            logged(97200000L, 1),
            logged(100800000L, 1),
            logged(104400000L, 1),
            logged(108000000L, 1),
            logged(111600000L, 1),
        )

        assertFalse(reviewDue(memory, entries, 259200000L))
    }

    @Test
    fun `example 8 - reviewDue, done, no entries, is false`() {
        val memory = ReviewMemory(firstSeen = 0L, done = true, timesAsked = 0, askAgainAt = 0L)

        assertFalse(reviewDue(memory, emptyList(), 2592000000L))
    }

    @Test
    fun `example 9 - reviewDue, timesAsked 2, no entries, is false`() {
        val memory = ReviewMemory(firstSeen = 0L, done = false, timesAsked = 2, askAgainAt = 0L)

        assertFalse(reviewDue(memory, emptyList(), 2592000000L))
    }

    @Test
    fun `example 10 - askLater, now 259200000, is timesAsked 1 and askAgainAt 2851200000`() {
        val memory = ReviewMemory(firstSeen = 0L, done = false, timesAsked = 0, askAgainAt = 0L)

        assertEquals(
            ReviewMemory(firstSeen = 0L, done = false, timesAsked = 1, askAgainAt = 2851200000L),
            askLater(memory, 259200000L),
        )
    }
}
