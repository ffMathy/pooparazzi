package com.ffmathy.pooparazzi.core.domain

import com.ffmathy.pooparazzi.core.model.Entry
import com.ffmathy.pooparazzi.core.model.FeedType
import com.ffmathy.pooparazzi.core.sample.SampleData.NOW_1432
import com.ffmathy.pooparazzi.core.sample.SampleData.TODAY
import com.ffmathy.pooparazzi.core.sample.SampleData.YESTERDAY
import com.ffmathy.pooparazzi.core.sample.SampleData.at
import org.junit.Assert.assertEquals
import org.junit.Test

/** [duplicateSleeps]: which copies of a sleep the one-time repair deletes. */
class DuplicateSleepsTest {

    private fun ids(entries: List<Entry>) = duplicateSleeps(entries, NOW_1432).map { it.id }

    @Test
    fun theSameNightOnTwoDevicesKeepsTheEarliest() {
        val phone = Entry.sleep(at(22, 0, YESTERDAY), at(6, 0), id = "phone")
        val watch = Entry.sleep(at(22, 10, YESTERDAY), at(6, 5), id = "watch")
        assertEquals(listOf("watch"), ids(listOf(watch, phone)))
    }

    @Test
    fun manyCopiesKeepOne() {
        val copies = List(4) { Entry.sleep(at(13, 0) + it * 60_000L, at(14, 0), id = "c$it") }
        assertEquals(listOf("c1", "c2", "c3"), ids(copies.reversed()))
    }

    @Test
    fun anEndedCopyIsKeptOverOneLeftRunning() {
        val running = Entry.sleep(at(12, 0), id = "running")
        val ended = Entry.sleep(at(12, 5), at(14, 20), id = "ended")
        assertEquals(listOf("running"), ids(listOf(running, ended)))
    }

    @Test
    fun equalSleepsKeepTheSmallestId() {
        val b = Entry.sleep(at(9, 0), at(10, 0), id = "b")
        val a = Entry.sleep(at(9, 0), at(10, 0), id = "a")
        assertEquals(listOf("b"), ids(listOf(b, a)))
    }

    @Test
    fun sleepsThatShareLessThanHalfAreKept() {
        // A nap inside a sleep that was forgotten for days, and two sleeps that only overlap a little, are no copies.
        val forgotten = Entry.sleep(at(20, 0, TODAY.minusDays(3)), at(9, 0), id = "forgotten")
        val nap = Entry.sleep(at(13, 0, YESTERDAY), at(14, 30, YESTERDAY), id = "nap")
        val morning = Entry.sleep(at(8, 0), at(10, 0), id = "morning")
        val late = Entry.sleep(at(9, 10), at(11, 0), id = "late")
        assertEquals(emptyList<String>(), ids(listOf(forgotten, nap, morning, late)))
    }

    @Test
    fun exactlyHalfOfTheLongerIsACopy() {
        val long = Entry.sleep(at(8, 0), at(10, 0), id = "long")
        val half = Entry.sleep(at(9, 0), at(10, 0), id = "half")
        assertEquals(listOf("half"), ids(listOf(long, half)))
    }

    @Test
    fun babiesDeletedEntriesAndOtherKindsAreApart() {
        val first = Entry.sleep(at(9, 0), at(10, 0), id = "first")
        val otherBaby = Entry.sleep(at(9, 0), at(10, 0), id = "other", babyId = "b2")
        val deleted = Entry.sleep(at(8, 59), at(10, 0), id = "deleted").copy(deleted = true)
        val feed = Entry.feed(FeedType.BOTTLE, at(9, 30), id = "feed")
        assertEquals(emptyList<String>(), ids(listOf(first, otherBaby, deleted, feed)))
    }

    @Test
    fun theResultDoesNotDependOnTheOrder() {
        val sleeps = listOf(
            Entry.sleep(at(22, 0, YESTERDAY), at(6, 0), id = "n1"),
            Entry.sleep(at(22, 1, YESTERDAY), at(6, 0), id = "n2"),
            Entry.sleep(at(13, 0), id = "r1"),
            Entry.sleep(at(13, 2), at(14, 30), id = "r2"),
        )
        val expected = listOf("n2", "r1")
        assertEquals(expected, ids(sleeps))
        assertEquals(expected, ids(sleeps.reversed()))
        assertEquals(expected, ids(sleeps.shuffled(java.util.Random(7))))
    }
}
