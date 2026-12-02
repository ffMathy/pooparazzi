package com.ffmathy.pooparazzi.core.domain

import com.ffmathy.pooparazzi.core.model.DiaperKind
import com.ffmathy.pooparazzi.core.model.Entry
import com.ffmathy.pooparazzi.core.model.EntryKind
import com.ffmathy.pooparazzi.core.model.FeedType
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import kotlin.math.ceil

/** The four averages of Statistics, in History's order (V1_ADDITIONS §4, §8: feeds · pee · poop · sleep). */
enum class StatsMetric {
    FEEDS, PEE, POOP, SLEEP;

    /** The parts a chart of this metric stacks, from the bottom up; their values always add up to the metric's. */
    val parts: List<StatsPart>
        get() = when (this) {
            FEEDS -> listOf(StatsPart.BREAST, StatsPart.BOTTLE, StatsPart.FOOD, StatsPart.JUST_THE_TIME)
            PEE -> listOf(StatsPart.PEE_ONLY, StatsPart.PEE_AND_POOP)
            POOP -> listOf(StatsPart.POOP_ONLY, StatsPart.PEE_AND_POOP)
            SLEEP -> listOf(StatsPart.BY_NIGHT, StatsPart.BY_DAY)
        }
}

/**
 * What a metric's value splits into on the stacked chart (V1_ADDITIONS §8.4): feeds by type ([JUST_THE_TIME] has
 * none), diapers alone or together ([PEE_AND_POOP] belongs to both pee and poop), and sleep minutes by night (the
 * night rule's hours, 19:00 to 07:00 by default) and by day. Counts for every part but the sleep ones, which are minutes.
 */
enum class StatsPart { BREAST, BOTTLE, FOOD, JUST_THE_TIME, PEE_ONLY, POOP_ONLY, PEE_AND_POOP, BY_NIGHT, BY_DAY }

/**
 * The one range Statistics shows (V1_ADDITIONS §8). Presets are relative to today and end yesterday; [Custom] is
 * absolute and is cut to the countable days on every build ([clamped]).
 */
sealed interface StatsRange {
    data object Last7Days : StatsRange
    data object Last30Days : StatsRange
    data object Last90Days : StatsRange
    data object AllDays : StatsRange

    data class Custom(val from: LocalDate, val to: LocalDate) : StatsRange {
        init {
            require(from <= to) { "from ($from) must not be after to ($to)" }
        }
    }
}

/** Why a day does or does not count (V1_ADDITIONS §8). */
enum class DayStatus {
    /** Something starts on the day: a logged day ("n of N days logged"). */
    COUNTED,

    /** Nothing at all starts on the day (forgotten, or the app was not used): left out of every average. */
    NOTHING_LOGGED,

    /** Before the first full day of logging (the first logged day is probably partial). */
    BEFORE_LOGGING,

    /** After the last counted day. Windows end there, so this does not occur in a [StatsReport]. */
    NOT_OVER,
}

/**
 * One local day of a window: its [counts] (exactly [dailyCounts], so what History shows for the day), how many
 * diapers and sleeps start on it, and the metrics it is unlike the other days for ([unusualFor], see [unusualDays]).
 */
data class StatsDay(
    val date: LocalDate,
    val status: DayStatus,
    val counts: DayCounts,
    val diaperStarts: Int,
    val sleepStarts: Int,
    val unusualFor: Set<StatsMetric> = emptySet(),
    val parts: Map<StatsPart, Long> = emptyMap(),
) {
    /** The day's value of [part]: a count, or minutes for the sleep parts. */
    fun part(part: StatsPart): Long = parts[part] ?: 0L

    /**
     * Whether the day counts for [metric]: something was logged on it and an entry of the metric's kind starts on it
     * (a feed for feeds, any diaper, plain changes included, for pee and poop, a sleep for sleep). A day without one
     * was probably forgotten for that kind, so it is left out rather than averaged in as 0.
     */
    fun counted(metric: StatsMetric): Boolean = status == DayStatus.COUNTED && when (metric) {
        StatsMetric.FEEDS -> counts.feeds > 0
        StatsMetric.PEE, StatsMetric.POOP -> diaperStarts > 0
        StatsMetric.SLEEP -> sleepStarts > 0
    }

    /** Counted for [metric] but unlike the other days (half or double logged, an odd day's sleep): noise. */
    fun unusual(metric: StatsMetric): Boolean = counted(metric) && metric in unusualFor

    /** Counted for [metric] and like the other days: part of the averages and of the bars' values. */
    fun averaged(metric: StatsMetric): Boolean = counted(metric) && metric !in unusualFor

    /** Feeds, pee or poop on the day, or its sleep in clock minutes. */
    fun value(metric: StatsMetric): Long = when (metric) {
        StatsMetric.FEEDS -> counts.feeds.toLong()
        StatsMetric.PEE -> counts.pee.toLong()
        StatsMetric.POOP -> counts.poop.toLong()
        StatsMetric.SLEEP -> counts.sleepMinutes
    }
}

/** [total] over [days] counted days. */
data class StatsAverage(val total: Long, val days: Int) {
    init {
        require(days >= 1) { "an average needs at least one day" }
    }

    /** A count per day in tenths, rounded half up: 67 is 6.7. */
    val tenths: Int get() = roundedTenths(total, days)

    /** Sleep per day in whole minutes, rounded half up. */
    val minutes: Long get() = roundedMinutes(total, days)

    /** The rounded value that is shown and drawn: minutes for [StatsMetric.SLEEP], otherwise tenths / 10. */
    fun shown(metric: StatsMetric): Double = if (metric == StatsMetric.SLEEP) minutes.toDouble() else tenths / 10.0
}

/** The days [from]..[to] (both included, oldest first). */
data class StatsWindow(val from: LocalDate, val to: LocalDate, val days: List<StatsDay>) {
    val dayCount: Int get() = days.size

    /** Days on which something was logged ("n of N days logged"). */
    val loggedDays: Int = days.count { it.status == DayStatus.COUNTED }

    fun countedDays(metric: StatsMetric): Int = days.count { it.counted(metric) }

    /** Counted days left out of [metric]'s average as noise. */
    fun unusualDays(metric: StatsMetric): Int = days.count { it.unusual(metric) }

    /** The average per counted day that is like the others, or null when no day counts for [metric]. */
    fun average(metric: StatsMetric): StatsAverage? {
        var total = 0L
        var counted = 0
        for (day in days) {
            if (day.averaged(metric)) {
                total += day.value(metric)
                counted++
            }
        }
        return if (counted == 0) null else StatsAverage(total, counted)
    }

    /** [part]'s average over the same days as [metric]'s [average], or null when no day counts for [metric]. */
    fun partAverage(metric: StatsMetric, part: StatsPart): StatsAverage? {
        var total = 0L
        var counted = 0
        for (day in days) {
            if (day.averaged(metric)) {
                total += day.part(part)
                counted++
            }
        }
        return if (counted == 0) null else StatsAverage(total, counted)
    }
}

/**
 * Everything Statistics shows (V1_ADDITIONS §8). [firstDay] is the day after the first logged day, [lastDay] is
 * yesterday; [range] is the effective range (a Custom one already clamped) and [window] is its days.
 *
 * @property soFar no whole day has been logged yet, so [firstDay] is the first logged day itself and [lastDay] is
 * today: the numbers count today so far (and move as it goes on) until the next midnight brings a whole day.
 */
data class StatsReport(
    val today: LocalDate,
    val firstDay: LocalDate,
    val lastDay: LocalDate,
    val range: StatsRange,
    val window: StatsWindow,
    val soFar: Boolean = false,
)

/** The local date of the earliest entry that is not deleted and starts at or before [now], or null. */
fun firstLoggedDay(entries: List<Entry>, now: Long, zone: ZoneId): LocalDate? =
    entries.asSequence()
        .filter { !it.deleted && it.startMillis <= now }
        .minOfOrNull { it.startMillis }
        ?.let { localDate(it, zone) }

/**
 * The statistics of [entries] at [now] in [zone] over [range]; null only when nothing is
 * logged. Only whole days up to yesterday count, so the numbers change at midnight or when an entry changes, never as
 * today goes on. Until there is a whole day (the first logged day is today or yesterday) it counts from the first
 * logged day through today so far instead ([StatsReport.soFar]), so a single entry already shows. One [dailyCounts]
 * call plus one pass over [entries]; their order does not matter.
 */
fun statsReport(
    entries: List<Entry>,
    now: Long,
    zone: ZoneId,
    range: StatsRange,
    nightStart: LocalTime = DEFAULT_NIGHT_START,
    nightEnd: LocalTime = DEFAULT_NIGHT_END,
): StatsReport? {
    val firstLogged = firstLoggedDay(entries, now, zone) ?: return null
    val today = localDate(now, zone)
    val soFar = firstLogged.plusDays(1) > today.minusDays(1)
    val lastDay = if (soFar) today else today.minusDays(1)
    val firstDay = if (soFar) firstLogged else firstLogged.plusDays(1)
    val effective = range.clamped(firstDay, lastDay)
    val (from, to) = effective.window(firstDay, lastDay)
    // Noise is judged among the days that count, so not from the first, partial day of logging.
    val unusual = if (maxOf(from, firstDay) > to) UnusualDays.NONE else unusualDays(entries, maxOf(from, firstDay), to, now, zone)
    return StatsReport(
        today = today,
        firstDay = firstDay,
        lastDay = lastDay,
        range = effective,
        window = StatsWindow(from, to, statsDays(entries, from, to, firstDay, unusual, now, zone, nightStart, nightEnd)),
        soFar = soFar,
    )
}

/** Every day from [from] to [to] with its counts, starts and status. */
private fun statsDays(
    entries: List<Entry>,
    from: LocalDate,
    to: LocalDate,
    firstDay: LocalDate,
    unusual: UnusualDays,
    now: Long,
    zone: ZoneId,
    nightStart: LocalTime,
    nightEnd: LocalTime,
): List<StatsDay> {
    val counts = dailyCounts(entries, from, to, now, zone)
    val anyStarts = IntArray(counts.size)
    val diaperStarts = IntArray(counts.size)
    val sleepStarts = IntArray(counts.size)
    val parts = List(counts.size) { LongArray(StatsPart.entries.size) }
    for (entry in entries) {
        if (entry.deleted || entry.startMillis > now) continue
        val index = ChronoUnit.DAYS.between(from, localDate(entry.startMillis, zone))
        if (index < 0 || index >= counts.size) continue
        val i = index.toInt()
        anyStarts[i]++
        when (entry.kind) {
            EntryKind.DIAPER -> {
                diaperStarts[i]++
                when (DiaperKind.of(entry.pee, entry.poop)) {
                    DiaperKind.PEE -> parts[i][StatsPart.PEE_ONLY.ordinal]++
                    DiaperKind.POOP -> parts[i][StatsPart.POOP_ONLY.ordinal]++
                    DiaperKind.BOTH -> parts[i][StatsPart.PEE_AND_POOP.ordinal]++
                    DiaperKind.PLAIN -> Unit
                }
            }
            EntryKind.SLEEP -> sleepStarts[i]++
            EntryKind.FEED -> parts[i][feedPart(entry.feedType).ordinal]++
        }
    }
    // Sleep minutes by night: those inside the night hours of the day (its early morning and its evening); the rest are by day.
    val sleeps = sleepMinuteRanges(entries, now)
    for (i in counts.indices) {
        val date = from.plusDays(i.toLong())
        val dayStart = date.atStartOfDay(zone).toInstant().toEpochMilli()
        val dayEnd = date.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli()
        val night = nightMinutes(sleeps, date, dayStart, dayEnd, zone, nightStart, nightEnd)
        parts[i][StatsPart.BY_NIGHT.ordinal] = night
        parts[i][StatsPart.BY_DAY.ordinal] = counts[i].sleepMinutes - night
    }
    return List(counts.size) { i ->
        val date = from.plusDays(i.toLong())
        val status = when {
            date > to -> DayStatus.NOT_OVER
            date < firstDay -> DayStatus.BEFORE_LOGGING
            anyStarts[i] == 0 -> DayStatus.NOTHING_LOGGED
            else -> DayStatus.COUNTED
        }
        val unusualFor = buildSet {
            if (date in unusual.feeds) add(StatsMetric.FEEDS)
            if (date in unusual.diapers) addAll(listOf(StatsMetric.PEE, StatsMetric.POOP))
            if (date in unusual.sleep) add(StatsMetric.SLEEP)
        }
        val dayParts = StatsPart.entries.associateWith { parts[i][it.ordinal] }
        StatsDay(date, status, counts[i], diaperStarts[i], sleepStarts[i], unusualFor, dayParts)
    }
}

/** The stacked part a feed of [type] counts in. */
private fun feedPart(type: FeedType?): StatsPart = when (type) {
    FeedType.BREAST -> StatsPart.BREAST
    FeedType.BOTTLE -> StatsPart.BOTTLE
    FeedType.FOOD -> StatsPart.FOOD
    null -> StatsPart.JUST_THE_TIME
}

/**
 * The minutes of [sleeps] on [date] ([dayStart] to [dayEnd]) inside the night hours: before [nightEnd] and from
 * [nightStart] on (or between them, for a night that does not cross midnight).
 */
private fun nightMinutes(
    sleeps: List<LongRange>,
    date: LocalDate,
    dayStart: Long,
    dayEnd: Long,
    zone: ZoneId,
    nightStart: LocalTime,
    nightEnd: LocalTime,
): Long {
    fun at(time: LocalTime): Long = date.atTime(time).atZone(zone).toInstant().toEpochMilli().coerceIn(dayStart, dayEnd)
    return if (nightStart > nightEnd) {
        sleepMinutesWithin(sleeps, dayStart, at(nightEnd)) + sleepMinutesWithin(sleeps, at(nightStart), dayEnd)
    } else {
        sleepMinutesWithin(sleeps, at(nightStart), at(nightEnd))
    }
}

/** The night rule's default hours (NightRule in the phone app): a stretch from 19:00 to 07:00 is by night. */
private val DEFAULT_NIGHT_START: LocalTime = LocalTime.of(19, 0)
private val DEFAULT_NIGHT_END: LocalTime = LocalTime.of(7, 0)

/** A Custom range cut to [firstDay]..[lastDay], or [StatsRange.Last30Days] when it lies entirely outside. Presets are unchanged. */
fun StatsRange.clamped(firstDay: LocalDate, lastDay: LocalDate): StatsRange = when (this) {
    is StatsRange.Custom ->
        if (to < firstDay || from > lastDay) StatsRange.Last30Days else StatsRange.Custom(maxOf(from, firstDay), minOf(to, lastDay))
    else -> this
}

/** [clamped], then a Custom range with the dates of a preset (the last 7, 30 or 90 days, or all days) becomes that preset. */
fun StatsRange.normalised(firstDay: LocalDate, lastDay: LocalDate): StatsRange {
    val range = clamped(firstDay, lastDay)
    if (range !is StatsRange.Custom) return range
    val dates = range.from to range.to
    return listOf(StatsRange.Last7Days, StatsRange.Last30Days, StatsRange.Last90Days, StatsRange.AllDays)
        .firstOrNull { it.window(firstDay, lastDay) == dates }
        ?: range
}

/** The first and last date this range covers: presets by their nominal dates (even before logging began), Custom clamped. */
fun StatsRange.window(firstDay: LocalDate, lastDay: LocalDate): Pair<LocalDate, LocalDate> = when (val range = clamped(firstDay, lastDay)) {
    StatsRange.Last7Days -> lastDay.minusDays(WEEK_DAYS - 1L) to lastDay
    StatsRange.Last30Days -> lastDay.minusDays(MONTH_DAYS - 1L) to lastDay
    StatsRange.Last90Days -> lastDay.minusDays(QUARTER_DAYS - 1L) to lastDay
    StatsRange.AllDays -> firstDay to lastDay
    is StatsRange.Custom -> range.from to range.to
}

/** The most bars a chart draws; up to this many days it draws one bar per day. */
const val MAX_DAILY_BARS = 62

/** Days per bar for a window of [dayCount] days: 1 up to 62 days, then 7, 14, … so a chart never has more than 62 bars. */
fun binDays(dayCount: Int): Int =
    if (dayCount <= MAX_DAILY_BARS) 1 else WEEK_DAYS * ((dayCount + MAX_DAILY_BARS * WEEK_DAYS - 1) / (MAX_DAILY_BARS * WEEK_DAYS))

/** [total] / [days] in tenths, rounded half up with integers only (5 / 4 = 1.25 is 13, where half-even would give 12). */
fun roundedTenths(total: Long, days: Int): Int = ((total * 20 + days) / (2L * days)).toInt()

/** [total] / [days] rounded half up to a whole number (859.5 minutes is 860). */
fun roundedMinutes(total: Long, days: Int): Long = (total * 2 + days) / (2L * days)

/**
 * One bar of a chart: the days [from]..[to], of which [countedDays] count for its metric and are like the others (their
 * [total]), and [unusualDays] count but are noise (their [unusualTotal]). A bar's value rests on its usual days only;
 * a bar with only unusual days is [unusual] (drawn apart, at their value), and one with neither is a gap.
 */
data class StatsBar(
    val from: LocalDate,
    val to: LocalDate,
    val total: Long,
    val countedDays: Int,
    val unusualTotal: Long = 0,
    val unusualDays: Int = 0,
    val parts: Map<StatsPart, Long> = emptyMap(),
    val unusualParts: Map<StatsPart, Long> = emptyMap(),
) {
    /**
     * [part]'s share of the bar, over the same days as [average]: its usual days, or its unusual days when it has only
     * those; null for a gap.
     */
    fun partAverage(part: StatsPart): StatsAverage? = when {
        countedDays > 0 -> StatsAverage(parts[part] ?: 0L, countedDays)
        unusualDays > 0 -> StatsAverage(unusualParts[part] ?: 0L, unusualDays)
        else -> null
    }

    /** [partAverage] per day, unrounded (what the stacked lines draw), or null for a gap. */
    fun partValue(part: StatsPart): Double? = partAverage(part)?.let { it.total.toDouble() / it.days }

    /** Only unusual days: drawn apart, and never the highest or lowest. */
    val unusual: Boolean get() = countedDays == 0 && unusualDays > 0

    /** The value per counted day (a whole day's value for a one-day bar), or null for a gap. */
    val value: Double? get() = average?.let { it.total.toDouble() / it.days }

    val average: StatsAverage? get() = when {
        countedDays > 0 -> StatsAverage(total, countedDays)
        unusualDays > 0 -> StatsAverage(unusualTotal, unusualDays)
        else -> null
    }
}

/**
 * The bar chart of [metric] over the report's window (V1_ADDITIONS §8).
 *
 * @property binDays days per bar; bars are cut from the end, so only the oldest can be shorter.
 * @property rangeLine the rounded average of the whole window, drawn dashed.
 * @property top the top of the scale: a whole count, or a whole hour of sleep in minutes.
 * @property highest the bar with the highest value (the latest of equal ones), null when nothing counts; unusual bars
 * are never it.
 * @property lowest the bar with the lowest value (the latest of equal ones), likewise.
 * @property gapDays days from the first full day of logging on that do not count for [metric].
 * @property unusualDays counted days that are noise for [metric] ([StatsDay.unusual]): drawn apart, out of the average.
 * @property daysBeforeLogging days before the first full day of logging.
 */
data class StatsChart(
    val metric: StatsMetric,
    val from: LocalDate,
    val to: LocalDate,
    val binDays: Int,
    val bars: List<StatsBar>,
    val rangeLine: Double?,
    val top: Double,
    val highest: StatsBar?,
    val lowest: StatsBar?,
    val gapDays: Int,
    val daysBeforeLogging: Int,
    val unusualDays: Int = 0,
    val partAverages: Map<StatsPart, StatsAverage?> = emptyMap(),
) {
    /** The parts stacked from the bottom up, in the legend's order. */
    val parts: List<StatsPart> get() = metric.parts

    /** No day of the window counts for [metric]. */
    val isEmpty: Boolean get() = highest == null
}

/** The chart of [metric] over [StatsReport.window]. */
fun StatsReport.chart(metric: StatsMetric): StatsChart {
    val days = window.days
    val n = days.size
    val bin = binDays(n)
    val count = (n + bin - 1) / bin
    val bars = List(count) { k ->
        val first = maxOf(0, n - (count - k) * bin)
        val last = n - (count - 1 - k) * bin - 1
        var total = 0L
        var counted = 0
        var unusualTotal = 0L
        var unusual = 0
        val parts = LongArray(metric.parts.size)
        val unusualParts = LongArray(metric.parts.size)
        for (i in first..last) {
            if (days[i].averaged(metric)) {
                total += days[i].value(metric)
                counted++
                metric.parts.forEachIndexed { p, part -> parts[p] += days[i].part(part) }
            } else if (days[i].unusual(metric)) {
                unusualTotal += days[i].value(metric)
                unusual++
                metric.parts.forEachIndexed { p, part -> unusualParts[p] += days[i].part(part) }
            }
        }
        StatsBar(
            days[first].date,
            days[last].date,
            total,
            counted,
            unusualTotal,
            unusual,
            metric.parts.withIndex().associate { (p, part) -> part to parts[p] },
            metric.parts.withIndex().associate { (p, part) -> part to unusualParts[p] },
        )
    }
    val rangeLine = window.average(metric)?.shown(metric)
    val peak = (bars.mapNotNull { it.value } + listOfNotNull(rangeLine)).maxOrNull() ?: 0.0
    val top = if (metric == StatsMetric.SLEEP) maxOf(60.0, ceil(peak / 60) * 60) else maxOf(1.0, ceil(peak))
    val valued = bars.filter { it.countedDays > 0 }
    return StatsChart(
        metric = metric,
        from = window.from,
        to = window.to,
        binDays = bin,
        bars = bars,
        rangeLine = rangeLine,
        top = top,
        highest = valued.maxWithOrNull(compareBy<StatsBar> { it.value }.thenBy { it.to }),
        lowest = valued.minWithOrNull(compareBy<StatsBar> { it.value }.thenByDescending { it.to }),
        gapDays = days.count { it.date >= firstDay && !it.counted(metric) },
        unusualDays = days.count { it.unusual(metric) },
        daysBeforeLogging = days.count { it.date < firstDay },
        partAverages = metric.parts.associateWith { window.partAverage(metric, it) },
    )
}

private const val WEEK_DAYS = 7
private const val MONTH_DAYS = 30
private const val QUARTER_DAYS = 90
