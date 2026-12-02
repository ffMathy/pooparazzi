// ail-derived-from: StatisticsChart@953bfa801efe867c
package com.ffmathy.pooparazzi.checks

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.click
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.performTouchInput
import java.time.LocalTime
import org.junit.Test

/**
 * End-to-end check for StatisticsChart: the open row's stacked chart and its parts, a pressed point and an unusual day,
 * on the real phone app.
 */
open class StatisticsChartChecks : Phone() {
    private val yesterday = daysAgo(1)
    private val from = rangeStart(30)

    /** Poop diapers at 9:00 on each of the last four days, and one more at 13:00 yesterday. */
    private fun poops() = inHistory {
        for (days in 4L downTo 1L) addPastDiaper(daysAgo(days), LocalTime.of(9, 0), poop = true)
        addPastDiaper(yesterday, LocalTime.of(13, 0), poop = true)
    }

    /** Presses the last point of the chart spoken "[kind] per day, …": yesterday's, at the plot's end. */
    private fun pressYesterdaysPoint(kind: String) {
        compose.onAllNodes(hasContentDescription("$kind per day, ", substring = true))[0]
            .performTouchInput { click(Offset(right - 5f, centerY)) }
        pass(600)
    }

    @Test
    fun `the open row's chart`() {
        freshInstall()
        poops()
        openStatistics()
        assertShows("2")
        assertShows(chartDate(from, from, yesterday))
        assertShows(chartDate(yesterday, from, yesterday))
        assertShows("Poop only 1.3")
        assertShows("Pee + poop 0.0")
        assertShows(
            "Poop per day, ${spokenDate(from, from, yesterday)} to ${spokenDate(yesterday, from, yesterday)}. " +
                "Highest 2 on ${spokenDay(yesterday, from, yesterday)}. Lowest 1 on ${spokenDay(daysAgo(2), from, yesterday)}. " +
                "Days before ${spokenDate(daysAgo(3), from, yesterday)} are left out. " +
                "Poop only 1.3 a day. Pee + poop 0.0 a day.",
        )
    }

    @Test
    fun `pressing a point shows its day, value and kinds`() {
        freshInstall()
        poops()
        openStatistics()
        pressYesterdaysPoint("Poop")
        waitFor("${shortDate(yesterday)} · 2")
        assertShows("Poop only 2")
        assertShows("Pee + poop 0")
        pressYesterdaysPoint("Poop")
        waitUntilGone("${shortDate(yesterday)} · 2")
        assertShows(chartDate(from, from, yesterday))
        assertShows("Poop only 1.3")
    }

    @Test
    fun `Feeds' chart stacks the feed types`() {
        freshInstall()
        inHistory {
            for (days in 4L downTo 1L) {
                val day = daysAgo(days)
                addPastFeed(day, LocalTime.of(7, 0), "Breast")
                addPastFeed(day, LocalTime.of(11, 0), "Bottle")
                addPastFeed(day, LocalTime.of(15, 0))
            }
            addPastFeed(yesterday, LocalTime.of(18, 0), "Food")
        }
        openStatistics()
        tap("Feeds")
        waitUntil("Feeds' chart") { showsPart("Feeds per day, ") }
        assertShows("3.3")
        assertShows("Breast 1.0")
        assertShows("Bottle 1.0")
        assertShows("Food 0.3")
        assertShows("Just the time 1.0")
        assertShowsPart("Breast 1.0 a day. Bottle 1.0 a day. Food 0.3 a day. Just the time 1.0 a day.")
        pressYesterdaysPoint("Feeds")
        waitFor("${shortDate(yesterday)} · 4")
        assertShows("Breast 1")
        assertShows("Bottle 1")
        assertShows("Food 1")
        assertShows("Just the time 1")
    }

    @Test
    fun `Sleep's chart stacks night and day`() {
        freshInstall()
        inHistory {
            for (days in 4L downTo 1L) {
                val day = daysAgo(days)
                addPastSleep(day, LocalTime.of(12, 0), day, LocalTime.of(13, 30))
                addPastSleep(day, LocalTime.of(21, 0), day, LocalTime.of(23, 0))
            }
        }
        openStatistics()
        tap("Sleep")
        waitUntil("Sleep's chart") { showsPart("Sleep per day, ") }
        assertShows("3h 30m")
        assertShows("By night 2h 00m")
        assertShows("By day 1h 30m")
    }

    @Test
    fun `an unusual day is grey and left out of the average`() {
        freshInstall()
        inHistory {
            for (days in 5L downTo 1L) addPastSleep(daysAgo(days), LocalTime.of(12, 0), daysAgo(days), LocalTime.of(13, 30))
            addPastSleep(yesterday, LocalTime.of(15, 0), yesterday, LocalTime.of(19, 0))
        }
        openStatistics()
        tap("Sleep")
        waitUntil("Sleep's chart") { showsPart("Sleep per day, ") }
        assertShows("1h 30m")
        assertShows("Unusual day")
        assertShows("Grey dots are days unlike the others, such as a half-logged day. They are left out of the average.")
        assertShowsPart("1 day unlike the others is left out of the average.")
        pressYesterdaysPoint("Sleep")
        waitFor("${shortDate(yesterday)} · 5h 30m · Unusual")
    }
}
