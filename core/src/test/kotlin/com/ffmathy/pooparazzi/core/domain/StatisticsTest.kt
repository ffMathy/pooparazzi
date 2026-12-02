package com.ffmathy.pooparazzi.core.domain

import com.ffmathy.pooparazzi.core.model.Entry
import com.ffmathy.pooparazzi.core.model.FeedType
import com.ffmathy.pooparazzi.core.sample.SampleData
import com.ffmathy.pooparazzi.core.sample.SampleData.NOW_0312
import com.ffmathy.pooparazzi.core.sample.SampleData.NOW_1432
import com.ffmathy.pooparazzi.core.sample.SampleData.TODAY
import com.ffmathy.pooparazzi.core.sample.SampleData.ZONE
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import kotlin.random.Random

private fun oct(day: Int) = LocalDate.of(2026, 10, day)
private fun sep(day: Int) = LocalDate.of(2026, 9, day)
private fun at(day: LocalDate, h: Int, m: Int = 0) = epochMillis(day, h, m, ZONE)

private fun report(entries: List<Entry> = SampleData.history(), range: StatsRange = StatsRange.Last30Days, now: Long = NOW_1432) =
    checkNotNull(statsReport(entries, now, ZONE, range)) { "no report" }

/** The bar without its parts, which [StatisticsPartsTest] checks. */
private fun StatsBar.totalsOnly() = copy(parts = emptyMap(), unusualParts = emptyMap())

private fun week(entries: List<Entry> = SampleData.history(), now: Long = NOW_1432) = report(entries, StatsRange.Last7Days, now).window

private fun month(entries: List<Entry> = SampleData.history(), now: Long = NOW_1432) = report(entries, StatsRange.Last30Days, now).window

/** Tenths of feeds, pee and poop, and minutes of sleep: the four averages as shown. */
private fun StatsWindow.averages(): List<Long?> = listOf(
    average(StatsMetric.FEEDS)?.tenths?.toLong(),
    average(StatsMetric.PEE)?.tenths?.toLong(),
    average(StatsMetric.POOP)?.tenths?.toLong(),
    average(StatsMetric.SLEEP)?.minutes,
)

/**
 * V1_ADDITIONS §8, fixture F1 at Mon 26 Oct 14:32: Fri 16 a feed (the first logged day); Sat 17 two feeds, a pee and a
 * sleep; Sun 18 only a poop; Mon 19 nothing; Tue 20 a feed, a plain change and a sleep; nothing after.
 */
private val F1 = listOf(
    Entry.feed(FeedType.BOTTLE, at(oct(16), 10), id = "fri-feed"),
    Entry.feed(FeedType.BOTTLE, at(oct(17), 8), id = "sat-feed-1"),
    Entry.diaper(at(oct(17), 9), pee = true, poop = false, id = "sat-pee"),
    Entry.feed(FeedType.BOTTLE, at(oct(17), 12), id = "sat-feed-2"),
    Entry.sleep(at(oct(17), 13), at(oct(17), 14, 30), id = "sat-sleep"),
    Entry.diaper(at(oct(18), 9), pee = false, poop = true, id = "sun-poop"),
    Entry.feed(FeedType.BOTTLE, at(oct(20), 8), id = "tue-feed"),
    Entry.diaper(at(oct(20), 9), pee = false, poop = false, id = "tue-plain"),
    Entry.sleep(at(oct(20), 13), at(oct(20), 15), id = "tue-sleep"),
)

/** Which days the windows cover, and how ranges are clamped and normalised (`history()` at Mon 26 Oct 14:32). */
class StatisticsWindowsTest {
    @Test
    fun lastSevenDaysAreTheSevenWholeDaysBeforeToday() {
        val week = week()
        assertEquals(oct(19) to oct(25), week.from to week.to)
        assertEquals(7, week.dayCount)
        assertEquals(oct(25), report().lastDay)
    }

    @Test
    fun lastThirtyDaysEndYesterday() {
        val month = month()
        assertEquals(sep(26) to oct(25), month.from to month.to)
        assertEquals(30, month.dayCount)
        assertEquals("the default comparison is the last 30 days", month, report().window)
    }

    @Test
    fun lastNinetyDaysKeepTheirDatesBeforeLogging() {
        val quarter = report(range = StatsRange.Last90Days).window
        assertEquals(LocalDate.of(2026, 7, 28) to oct(25), quarter.from to quarter.to)
        assertEquals(90, quarter.dayCount)
        assertEquals(33, quarter.loggedDays)
    }

    @Test
    fun allDaysStartTheDayAfterTheFirstEntry() {
        val all = report(range = StatsRange.AllDays)
        assertEquals("history() starts on Tue 22 Sep, a partial day", sep(23), all.firstDay)
        assertEquals(sep(23) to oct(25), all.window.from to all.window.to)
    }

    @Test
    fun aCustomRangeIsClampedOnEveryBuild() {
        assertEquals(StatsRange.Custom(sep(23), oct(25)), report(range = StatsRange.Custom(LocalDate.of(2026, 9, 1), oct(26))).range)
        assertEquals(StatsRange.Custom(oct(1), oct(10)), report(range = StatsRange.Custom(oct(1), oct(10))).range)
        assertEquals(StatsRange.Last30Days, report(range = StatsRange.Custom(sep(1), sep(10))).range)
    }

    @Test
    fun aConfirmedRangeEqualToAPresetBecomesThePreset() {
        assertEquals(StatsRange.Last7Days, StatsRange.Custom(oct(19), oct(25)).normalised(sep(23), oct(25)))
        assertEquals(StatsRange.Last30Days, StatsRange.Custom(sep(26), oct(25)).normalised(sep(23), oct(25)))
        assertEquals(StatsRange.AllDays, StatsRange.Custom(sep(1), oct(25)).normalised(sep(23), oct(25)))
        assertEquals(StatsRange.Custom(oct(1), oct(10)), StatsRange.Custom(oct(1), oct(10)).normalised(sep(23), oct(25)))
        assertEquals(
            StatsRange.Last90Days,
            StatsRange.Custom(LocalDate.of(2026, 7, 28), oct(25)).normalised(LocalDate.of(2026, 7, 1), oct(25)),
        )
    }

    @Test
    fun theNumbersDoNotMoveDuringTheDay() {
        assertEquals(report(now = NOW_0312), report(now = NOW_1432))
    }
}

/** The four averages of `history()` and the half-up rounding. */
class StatisticsAveragesTest {
    @Test
    fun theWeekAverages6point7Feeds7point9Pee0point7Poop14h01mSleep() {
        val week = week()
        assertEquals(listOf(67, 79, 7, 841L), week.averages())
        assertEquals(7, week.loggedDays)
    }

    @Test
    fun theMonthAverages7point1Feeds7point6Pee1point8Poop14h07mSleep() {
        assertEquals(listOf(71, 76, 18, 847L), month().averages())
    }

    @Test
    fun ninetyAndAllDaysAverageTheSame33Days() {
        assertEquals(listOf(72, 76, 18, 840L), report(range = StatsRange.Last90Days).window.averages())
        assertEquals(listOf(72, 76, 18, 840L), report(range = StatsRange.AllDays).window.averages())
    }

    @Test
    fun aFortnightRoundsSleepHalfUp() {
        // 12 033 minutes over 14 days is 859.5.
        assertEquals(listOf(71, 75, 17, 860L), report(range = StatsRange.Custom(oct(5), oct(18))).window.averages())
    }

    @Test
    fun roundingIsHalfUp() {
        assertEquals(13, roundedTenths(5, 4))
        assertEquals(3, roundedTenths(1, 4))
        assertEquals(1, roundedTenths(1, 8))
        assertEquals(4, roundedTenths(3, 8))
        assertEquals(421L, roundedMinutes(841, 2))
        assertEquals(1L, roundedMinutes(1, 2))
    }

    @Test
    fun twoForgottenDaysLeaveTwentyEightOfThirty() {
        val month = month(SampleData.historyWithGaps())
        assertEquals(listOf(71, 77, 18, 846L), month.averages())
        assertEquals(28, month.loggedDays)
        val byDate = month.days.associateBy { it.date }
        assertEquals(DayStatus.NOTHING_LOGGED, byDate.getValue(oct(13)).status)
        assertEquals(DayStatus.NOTHING_LOGGED, byDate.getValue(oct(14)).status)
        assertEquals(DayStatus.COUNTED, byDate.getValue(oct(15)).status)
        assertEquals(863L, byDate.getValue(oct(15)).counts.sleepMinutes)
    }
}

/** Which days count for which kind (fixture F1 and small logs). */
class StatisticsDaysTest {
    @Test
    fun forgottenKindsAreLeftOutPerKind() {
        assertEquals(listOf(15, 3, 3, 105L), month(F1).averages())
        assertEquals(3, month(F1).loggedDays)
        assertEquals(listOf(10, 0, 0, 120L), week(F1).averages())
        assertEquals(1, week(F1).loggedDays)
    }

    @Test
    fun aPlainChangeIsARealZeroForPeeAndPoop() {
        val tuesday = week(F1).days.single { it.date == oct(20) }
        assertTrue(tuesday.counted(StatsMetric.PEE))
        assertTrue(tuesday.counted(StatsMetric.POOP))
        assertEquals(0L, tuesday.value(StatsMetric.PEE))
        assertEquals(0L, tuesday.value(StatsMetric.POOP))
    }

    @Test
    fun theFirstLoggedDayIsBeforeLogging() {
        val days = month(F1).days.associateBy { it.date }
        assertEquals(DayStatus.BEFORE_LOGGING, days.getValue(oct(16)).status)
        assertEquals(DayStatus.COUNTED, days.getValue(oct(17)).status)
        assertEquals(DayStatus.NOTHING_LOGGED, days.getValue(oct(19)).status)
    }

    @Test
    fun aSleepTailAloneDoesNotCountADay() {
        val entries = listOf(
            Entry.feed(null, at(oct(18), 10), id = "sun"),
            Entry.feed(null, at(oct(19), 10), id = "mon"),
            Entry.feed(null, at(oct(21), 10), id = "wed"),
            Entry.sleep(at(oct(19), 22), at(oct(20), 6), id = "night"),
        )
        val week = week(entries)
        val tuesday = week.days.single { it.date == oct(20) }
        assertEquals(DayStatus.NOTHING_LOGGED, tuesday.status)
        assertEquals(360L, tuesday.counts.sleepMinutes)
        assertEquals(listOf(10, null, null, 120L), week.averages())
    }

    @Test
    fun aForgottenRunningSleepCountsOnlyOnTheDayItStarted() {
        val entries = listOf(
            Entry.feed(null, at(oct(15), 10), id = "thu"),
            Entry.feed(null, at(oct(16), 10), id = "fri"),
            Entry.feed(null, at(oct(17), 10), id = "sat"),
            Entry.sleep(at(oct(17), 20), id = "forgotten"),
        )
        val week = week(entries)
        assertEquals(listOf(null, null, null, null), week.averages())
        assertEquals(0, week.loggedDays)
        assertEquals(listOf(10, null, null, 240L), month(entries).averages())
    }

    @Test
    fun aRunningSleepCountsUpToMidnightOfYesterday() {
        val entries = listOf(
            Entry.feed(null, at(oct(24), 10), id = "sat"),
            Entry.feed(null, at(oct(25), 10), id = "sun"),
            Entry.sleep(at(oct(25), 22), id = "running"),
        )
        listOf(NOW_0312, NOW_1432).forEach { now ->
            assertEquals(listOf(10, null, null, 120L), week(entries, now = now).averages())
        }
    }

    @Test
    fun sleepAcrossMidnightCountsOnBothDaysThatHaveASleep() {
        val entries = listOf(
            Entry.feed(null, at(oct(20), 10), id = "tue"),
            Entry.feed(null, at(oct(21), 10), id = "wed"),
            Entry.sleep(at(oct(21), 22), at(oct(22), 6), id = "night"),
            Entry.sleep(at(oct(22), 13), at(oct(22), 14), id = "nap"),
        )
        // Wed 120 + Thu (360 + 60), over the 2 days a sleep starts on.
        assertEquals(270L, week(entries).average(StatsMetric.SLEEP)?.minutes)
    }

    @Test
    fun deletedAndFutureEntriesAreIgnored() {
        val entries = SampleData.history() +
            Entry.feed(null, at(sep(10), 10), id = "deleted").copy(deleted = true) +
            Entry.feed(null, at(TODAY, 15), id = "future")
        val withExtras = report(entries)
        assertEquals(sep(23), withExtras.firstDay)
        assertEquals(month(), withExtras.window)
    }
}

/** DST days in Copenhagen: Sun 29 Mar 2026 has 23 hours, Sun 25 Oct 2026 has 25. Sleep minutes are real minutes. */
class StatisticsDstTest {
    @Test
    fun fallBackDayKeepsItsRealMinutes() {
        val entries = listOf(
            Entry.feed(null, at(oct(23), 10), id = "fri"),
            Entry.sleep(at(oct(24), 23), at(oct(25), 5), id = "night"),
            Entry.sleep(at(oct(25), 13), at(oct(25), 14), id = "nap"),
        )
        val week = week(entries)
        assertEquals(listOf(60L, 420L), week.days.filter { it.counted(StatsMetric.SLEEP) }.map { it.counts.sleepMinutes })
        assertEquals(240L, week.average(StatsMetric.SLEEP)?.minutes)
    }

    @Test
    fun springForwardDayKeepsItsRealMinutes() {
        val march = { day: Int -> LocalDate.of(2026, 3, day) }
        val entries = listOf(
            Entry.feed(null, at(march(27), 10), id = "fri"),
            Entry.sleep(at(march(28), 23), at(march(29), 5), id = "night"),
            Entry.sleep(at(march(29), 13), at(march(29), 14), id = "nap"),
        )
        val week = week(entries, now = at(march(31), 12))
        val days = week.days.associateBy { it.date }
        assertEquals(60L, days.getValue(march(28)).counts.sleepMinutes)
        assertEquals(300L, days.getValue(march(29)).counts.sleepMinutes)
        assertEquals(DayStatus.NOTHING_LOGGED, days.getValue(march(30)).status)
        assertEquals(180L, week.average(StatsMetric.SLEEP)?.minutes)
    }
}

/** The bars, line and scale of the chart. */
class StatisticsChartTest {
    @Test
    fun theDefaultPoopChartIsThirtyDays() {
        val chart = report().chart(StatsMetric.POOP)
        assertEquals(1, chart.binDays)
        assertEquals(
            listOf(3, 3, 4, 4, 3, 2, 2, 3, 0, 2, 1, 5, 2, 2, 1, 0, 3, 2, 1, 2, 1, 2, 0, 0, 1, 0, 1, 0, 2, 1).map { it.toDouble() },
            chart.bars.map { it.value },
        )
        assertEquals(1.8, chart.rangeLine)
        assertEquals(5.0, chart.top, 0.0)
        assertEquals(oct(7), chart.highest?.from)
        assertEquals("the latest of the zeros", oct(23), chart.lowest?.from)
        assertEquals(0, chart.gapDays)
        assertEquals(0, chart.daysBeforeLogging)
    }

    @Test
    fun sleepIsInMinutesAndTheScaleEndsOnAnHour() {
        val chart = report().chart(StatsMetric.SLEEP)
        assertEquals(847.0, chart.rangeLine)
        assertEquals(960.0, chart.top, 0.0)
        assertEquals(oct(2), chart.highest?.from)
        assertEquals(927.0, chart.highest?.value)
        assertEquals(sep(26), chart.lowest?.from)
        assertEquals(684.0, chart.lowest?.value)
    }

    @Test
    fun gapsAreNullAndZerosAreZero() {
        val chart = report(F1).chart(StatsMetric.POOP)
        val values = chart.bars.map { it.value }
        assertEquals(List(21) { null }, values.take(21))
        assertEquals(listOf(0.0, 1.0, null, 0.0), values.subList(21, 25))
        assertEquals(List(5) { null }, values.takeLast(5))
        assertEquals(6, chart.gapDays)
        assertEquals(21, chart.daysBeforeLogging)
        assertEquals(1.0, chart.top, 0.0)
        assertEquals(0.3, chart.rangeLine)
        assertEquals(oct(18), chart.highest?.from)
        assertEquals(oct(20), chart.lowest?.from)
    }

    @Test
    fun binDaysByLength() {
        assertEquals(listOf(1, 1, 7, 7, 7, 14, 14, 21), listOf(1, 62, 63, 180, 434, 435, 868, 869).map(::binDays))
        (1..2000).forEach { n -> assertTrue("$n days", (n + binDays(n) - 1) / binDays(n) <= MAX_DAILY_BARS) }
    }

    @Test
    fun halfAYearIsTwentySixSevenDayBarsEndingYesterday() {
        val chart = report(SampleData.history(days = 200), StatsRange.Custom(LocalDate.of(2026, 4, 29), oct(25))).chart(StatsMetric.POOP)
        assertEquals(26, chart.bars.size)
        assertEquals(StatsBar(LocalDate.of(2026, 4, 29), LocalDate.of(2026, 5, 3), total = 15, countedDays = 5), chart.bars.first().totalsOnly())
        assertEquals(StatsBar(oct(19), oct(25), total = 13, countedDays = 7), chart.bars.last().totalsOnly())
        assertEquals(2.2, chart.rangeLine)
        assertEquals(4.0, chart.top, 0.0)
        assertEquals(StatsBar(LocalDate.of(2026, 5, 11), LocalDate.of(2026, 5, 17), total = 23, countedDays = 7), chart.highest?.totalsOnly())
        assertEquals(StatsBar(LocalDate.of(2026, 8, 17), LocalDate.of(2026, 8, 23), total = 8, countedDays = 7), chart.lowest?.totalsOnly())
    }

    @Test
    fun lastNinetyDaysShowsTheDaysBeforeLoggingAsEmptyBars() {
        val chart = report(range = StatsRange.Last90Days).chart(StatsMetric.POOP)
        assertEquals(13, chart.bars.size)
        assertEquals(LocalDate.of(2026, 7, 28) to LocalDate.of(2026, 8, 2), chart.bars.first().from to chart.bars.first().to)
        assertEquals(List(8) { 0 }, chart.bars.take(8).map { it.countedDays })
        assertEquals(StatsBar(sep(21), sep(27), total = 14, countedDays = 5), chart.bars[8].totalsOnly())
        assertEquals(StatsBar(oct(19), oct(25), total = 5, countedDays = 7), chart.bars[12].totalsOnly())
        assertEquals(0, chart.gapDays)
        assertEquals(57, chart.daysBeforeLogging)
    }

    @Test
    fun lastSevenDaysAreSevenDailyBars() {
        val chart = report(range = StatsRange.Last7Days).chart(StatsMetric.POOP)
        assertEquals(1, chart.binDays)
        assertEquals(listOf(0, 1, 0, 1, 0, 2, 1).map { it.toDouble() }, chart.bars.map { it.value })
        assertEquals(0.7, chart.rangeLine)
        assertEquals(oct(19) to oct(25), chart.from to chart.to)
    }
}

/** Too little to count, and input order. */
class StatisticsEdgeTest {
    @Test
    fun anEmptyLogHasNoReport() {
        assertNull(statsReport(emptyList(), NOW_1432, ZONE, StatsRange.Last30Days))
    }

    @Test
    fun beforeAWholeDayItCountsTodaySoFar() {
        // The scenario starts Sun 22:40: Sun evening and Mon until 14:32, with no whole day yet.
        val soFar = report(SampleData.scenario())
        assertTrue(soFar.soFar)
        assertEquals(oct(25), soFar.firstDay)
        assertEquals(TODAY, soFar.lastDay)
        val week = week(SampleData.scenario())
        assertEquals(oct(20) to TODAY, week.from to week.to)
        assertEquals(2, week.loggedDays)
        // Feeds and diapers only today; sleep Sun 80 and Mon 477 minutes, 278.5 rounded up.
        assertEquals(listOf(50L, 40L, 20L, 279L), week.averages())
        assertEquals(week.averages(), soFar.window.averages())
    }

    @Test
    fun aSingleEntryIsEnough() {
        val single = report(listOf(Entry.diaper(at(TODAY, 9), pee = false, poop = true, id = "first")))
        assertTrue(single.soFar)
        assertEquals(TODAY to TODAY, single.firstDay to single.lastDay)
        assertEquals(listOf(null, 0L, 10L, null), single.window.averages())
        assertEquals(1, single.window.loggedDays)
        assertEquals(StatsBar(TODAY, TODAY, total = 1, countedDays = 1), single.chart(StatsMetric.POOP).bars.last().totalsOnly())
    }

    @Test
    fun aWholeDayEndsTheSoFarCount() {
        assertFalse(report().soFar)
        assertFalse(report(listOf(Entry.feed(null, at(oct(24), 15), id = "sat"))).soFar)
    }

    @Test
    fun theFirstFullDayIsTheDayAfterTheFirstEntry() {
        val only = report(listOf(Entry.feed(null, at(oct(24), 15), id = "sat")))
        assertEquals(oct(25), only.firstDay)
        assertEquals(oct(25), only.lastDay)
        assertEquals(listOf(null, null, null, null), only.window.averages())
        assertEquals(0, only.window.loggedDays)
        assertTrue(only.chart(StatsMetric.POOP).isEmpty)
    }

    @Test
    fun inputOrderDoesNotMatter() {
        assertEquals(report(), report(SampleData.history().shuffled(Random(7))))
    }
}

/** Days unlike the others (noise) are drawn apart and left out of the averages (`history()` at Mon 26 Oct 14:32). */
class StatisticsNoiseTest {
    /** `history()` with Sat 10 Oct logged only until 06:00: a half-logged day. */
    private val halfLogged = SampleData.history().filterNot { it.startMillis >= at(oct(10), 6) && it.startMillis < at(oct(11), 0) }

    private fun StatsWindow.day(date: LocalDate) = days.single { it.date == date }

    @Test
    fun theSampleMonthHasNoUnusualDays() {
        val window = month()
        StatsMetric.entries.forEach { assertEquals(0, window.unusualDays(it)) }
    }

    @Test
    fun aHalfLoggedDayIsUnusualForEveryKind() {
        val window = month(halfLogged)
        StatsMetric.entries.forEach { metric ->
            assertTrue("$metric", window.day(oct(10)).unusual(metric))
            assertEquals("$metric", 1, window.unusualDays(metric))
        }
    }

    @Test
    fun theAveragesLeaveTheUnusualDayOut() {
        val window = month(halfLogged)
        StatsMetric.entries.forEach { metric ->
            val usual = window.days.filter { it.counted(metric) && it.date != oct(10) }
            assertEquals("$metric", StatsAverage(usual.sumOf { it.value(metric) }, usual.size), window.average(metric))
        }
        // Still logged: it is part of the coverage, only not of the averages.
        assertEquals(30, window.loggedDays)
    }

    @Test
    fun theUnusualDaysBarIsDrawnApartAndIsNeverTheLowest() {
        val chart = report(halfLogged).chart(StatsMetric.FEEDS)
        val bar = chart.bars.single { it.from == oct(10) }
        assertTrue(bar.unusual)
        assertEquals(0, bar.countedDays)
        assertEquals(1, bar.unusualDays)
        assertEquals(month(halfLogged).day(oct(10)).value(StatsMetric.FEEDS).toDouble(), bar.value)
        assertEquals(1, chart.unusualDays)
        assertTrue(chart.lowest != bar && chart.highest != bar)
        assertTrue(chart.bars.filter { it != bar }.none { it.unusual })
    }

    @Test
    fun aDoubleLoggedDayIsUnusualForFeedsOnly() {
        val day = oct(14)
        val twice = SampleData.history() + SampleData.history()
            .filter { it.kind == com.ffmathy.pooparazzi.core.model.EntryKind.FEED && localDate(it.startMillis, ZONE) == day }
            .map { Entry.feed(FeedType.BOTTLE, it.startMillis + 90 * 60_000L, id = it.id + "-again") }
        val window = month(twice)
        assertTrue(window.day(day).unusual(StatsMetric.FEEDS))
        assertFalse(window.day(day).unusual(StatsMetric.SLEEP))
        assertFalse(window.day(day).unusual(StatsMetric.PEE))
        // The other days' average, without the doubled day.
        val usual = window.days.filter { it.counted(StatsMetric.FEEDS) && it.date != day }
        assertEquals(StatsAverage(usual.sumOf { it.value(StatsMetric.FEEDS) }, usual.size), window.average(StatsMetric.FEEDS))
    }

    @Test
    fun aBarOfSeveralDaysAveragesItsUsualDaysOnly() {
        val bar = StatsBar(oct(5), oct(11), total = 6 * 800L, countedDays = 6, unusualTotal = 200, unusualDays = 1)
        assertEquals(800.0, bar.value)
        assertFalse(bar.unusual)
    }
}

/** The parts a chart stacks (V1_ADDITIONS §8.4): feeds by type, diapers alone or together, sleep by night and by day. */
class StatisticsPartsTest {
    /** Fri 16 is the first logged day; Sat 17 to Mon 19 count. */
    private val entries = buildList {
        add(Entry.feed(FeedType.BREAST, at(oct(16), 10), id = "first"))
        for (day in 17..19) {
            add(Entry.feed(FeedType.BREAST, at(oct(day), 7), id = "breast-$day"))
            add(Entry.feed(FeedType.BOTTLE, at(oct(day), 11), id = "bottle-$day"))
            add(Entry.feed(null, at(oct(day), 15), id = "time-$day"))
            add(Entry.diaper(at(oct(day), 9), pee = true, poop = false, id = "pee-$day"))
            add(Entry.diaper(at(oct(day), 10), pee = true, poop = true, id = "both-$day"))
            add(Entry.sleep(at(oct(day), 12), at(oct(day), 13, 30), id = "nap-$day"))
            add(Entry.sleep(at(oct(day), 21), at(oct(day), 23), id = "night-$day"))
        }
        add(Entry.feed(FeedType.FOOD, at(oct(19), 18), id = "food"))
    }
    private val report = checkNotNull(statsReport(entries, at(oct(20), 12), ZONE, StatsRange.AllDays))

    @Test
    fun feedsSplitByType() {
        val chart = report.chart(StatsMetric.FEEDS)
        assertEquals(listOf(StatsPart.BREAST, StatsPart.BOTTLE, StatsPart.FOOD, StatsPart.JUST_THE_TIME), chart.parts)
        assertEquals(listOf(10, 10, 3, 10), chart.parts.map { chart.partAverages.getValue(it)?.tenths })
        assertEquals(33, report.window.average(StatsMetric.FEEDS)?.tenths)
        val monday = chart.bars.last()
        assertEquals(listOf(1L, 1L, 1L, 1L), chart.parts.map { monday.partAverage(it)?.total })
    }

    @Test
    fun diapersSplitAloneAndTogether() {
        val pee = report.chart(StatsMetric.PEE)
        assertEquals(listOf(10, 10), pee.parts.map { pee.partAverages.getValue(it)?.tenths })
        val poop = report.chart(StatsMetric.POOP)
        assertEquals(listOf(StatsPart.POOP_ONLY, StatsPart.PEE_AND_POOP), poop.parts)
        assertEquals(listOf(0, 10), poop.parts.map { poop.partAverages.getValue(it)?.tenths })
    }

    @Test
    fun sleepSplitsByNightAndByDayAndAddsUp() {
        val chart = report.chart(StatsMetric.SLEEP)
        assertEquals(listOf(120L, 90L), chart.parts.map { chart.partAverages.getValue(it)?.minutes })
        assertEquals(210L, report.window.average(StatsMetric.SLEEP)?.minutes)
    }

    @Test
    fun aSleepAcrossMidnightIsByNightOnBothDays() {
        val sleeps = listOf(
            Entry.feed(null, at(oct(16), 10), id = "first"),
            Entry.sleep(at(oct(17), 18), at(oct(18), 8), id = "long"),
        )
        val days = checkNotNull(statsReport(sleeps, at(oct(20), 12), ZONE, StatsRange.AllDays)).window.days
        val sat = days.first { it.date == oct(17) }
        val sun = days.first { it.date == oct(18) }
        assertEquals(300L to 60L, sat.part(StatsPart.BY_NIGHT) to sat.part(StatsPart.BY_DAY))
        assertEquals(420L to 60L, sun.part(StatsPart.BY_NIGHT) to sun.part(StatsPart.BY_DAY))
    }
}
