// ail-derived-from: WatchTime@18d76a55362a92fd
package com.ffmathy.pooparazzi.checks

import org.junit.Test

/** End-to-end check for WatchTime: Time from Logged, −5m and +5m, the crown, Done, on the real watch app. */
open class WatchTimeChecks : Watch() {
    /** A food feed, then its time on Logged: Time, once it takes taps. Returns the feed's time. */
    private fun openTimeForFood(): String {
        val fed = logFood()
        waitOutLoggedInertStart()
        tap("Food at $fed")
        waitFor("Feed, $fed")
        pass(600)
        return fed
    }

    @Test
    fun `moving a feed's time`() {
        freshInstall()
        val fed = logFood()
        waitOutLoggedInertStart()
        tap("Food at $fed")
        waitFor("Feed, $fed")
        assertShows("Feed")
        assertShows(fed)
        // The steps show "−5m" and "+5m"; they are spoken as below.
        assertShows("Done")
        assertCannotTap("5 minutes earlier")
        pass(600)
        assertCanTap("5 minutes earlier")
        assertCannotTap("5 minutes later")
        assertCanTap("Done")
    }

    @Test
    fun `moving a feed's time back ten minutes`() {
        freshInstall()
        val fed = openTimeForFood()
        tap("5 minutes earlier")
        tap("5 minutes earlier")
        val moved = shownTime("Feed, ", ", 10 minutes earlier", minutesFromNow = -10)
        assertShows("Feed · −10m")
        assertShows(moved)
        assertCanTap("5 minutes later")
        tap("Done")
        waitFor("Food at $moved")
        assertGone("Food at $fed")
        closeLogged()
        assertShows("Feed. Last feed, food, ${spokenWatchMinutes(clockMinutesBetween(moved, clock()))} ago, at $moved")
        assertShowsPart("${clockMinutesBetween(moved, clock())}m")
    }

    @Test
    fun `the crown moves the time a minute a step`() {
        freshInstall()
        openTimeForFood()
        turnCrown(-3)
        waitFor("Feed · −3m")
        turnCrown(1)
        waitFor("Feed · −2m")
        shownTime("Feed, ", ", 2 minutes earlier", minutesFromNow = -2)
    }

    @Test
    fun `turning the crown on logged opens time`() {
        freshInstall()
        val changed = logPlainDiaper()
        turnCrown(1)
        waitFor("Diaper, $changed")
        assertShows("Diaper")
        assertShows("Done")
    }

    @Test
    fun `swiping back from time keeps the time`() {
        freshInstall()
        val fed = openTimeForFood()
        tap("5 minutes earlier")
        waitFor("Feed · −5m")
        swipeToDismiss()
        waitFor("Food at $fed")
        assertGone("Feed · −5m")
        assertShows("Undo")
    }

    @Test
    fun `a feed moved back during a sleep ends it at the moved time`() {
        freshInstall()
        sleepStartedMinutesAgo(20)
        openTimeForFood()
        tap("5 minutes earlier")
        tap("5 minutes earlier")
        val moved = shownTime("Feed, ", ", 10 minutes earlier", minutesFromNow = -10)
        tap("Done")
        waitFor("Food at $moved")
        assertShows("Woke up too")
        closeLogged()
        waitFor("Start sleep")
        assertShowsPart("Awake since $moved")
    }

    @Test
    fun `a feed moved to before the sleep began leaves it running`() {
        freshInstall()
        val start = sleepStartedMinutesAgo(5)
        openTimeForFood()
        tap("5 minutes earlier")
        tap("5 minutes earlier")
        val moved = shownTime("Feed, ", ", 10 minutes earlier", minutesFromNow = -10)
        tap("Done")
        waitFor("Food at $moved")
        assertGone("Woke up too")
        closeLogged()
        waitFor("Woke up, end sleep")
        waitFor("Asleep ${clockMinutesBetween(start, clock())}m")
        assertShowsPart("Asleep since $start")
    }

    @Test
    fun `a diaper moved to before the sleep began leaves it running`() {
        freshInstall()
        val start = sleepStartedMinutesAgo(5)
        val changed = logPlainDiaper()
        waitFor("Woke up too")
        waitOutLoggedInertStart()
        tap("Diaper at $changed")
        waitFor("Diaper, $changed")
        pass(600)
        tap("5 minutes earlier")
        tap("5 minutes earlier")
        val moved = shownTime("Diaper, ", ", 10 minutes earlier", minutesFromNow = -10)
        tap("Done")
        waitFor("Diaper at $moved")
        assertGone("Woke up too")
        closeLogged()
        waitFor("Woke up, end sleep")
        waitFor("Asleep ${clockMinutesBetween(start, clock())}m")
        assertShowsPart("Asleep since $start")
    }

    @Test
    fun `moving a sleep's start`() {
        freshInstall()
        val start = sleepStartedMinutesAgo(10)
        waitFor("Asleep ${clockMinutesBetween(start, clock())}m")
        assertShowsPart("Asleep since $start")
    }

    @Test
    fun `a wake-up stays a minute after the sleep's start`() {
        freshInstall()
        val start = sleepStartedMinutesAgo(10)
        tap("Woke up, end sleep")
        val woke = shownTime("Woke up at ")
        waitOutLoggedInertStart()
        tap("Woke up at $woke")
        waitFor("Woke up, $woke")
        pass(600)
        tap("5 minutes earlier")
        tap("5 minutes earlier")
        // The earliest wake-up is a minute after the start to the second, so the offset depends on the seconds.
        waitUntil("−5m at its limit") { !canTap("5 minutes earlier") }
        val offset = (8L..10L).firstOrNull { shows("Woke up · −${it}m") } ?: throw AssertionError("no offset of 8 to 10 minutes:\n${screen()}")
        val earliest = shownTime("Woke up, ", ", $offset minutes earlier", minutesFromNow = -offset)
        val slept = clockMinutesBetween(start, earliest)
        org.junit.Assert.assertTrue("the wake-up $earliest is a minute or two after $start", slept in 1L..2L)
        tap("Done")
        waitFor("Woke up at $earliest")
        assertShows("Slept ${slept}m")
    }
}
