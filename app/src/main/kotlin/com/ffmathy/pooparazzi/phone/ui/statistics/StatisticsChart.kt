package com.ffmathy.pooparazzi.phone.ui.statistics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.awaitHorizontalTouchSlopOrCancellation
import androidx.compose.foundation.gestures.horizontalDrag
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.PointerType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ffmathy.pooparazzi.core.domain.StatsBar
import com.ffmathy.pooparazzi.core.domain.StatsChart
import com.ffmathy.pooparazzi.core.domain.StatsMetric
import com.ffmathy.pooparazzi.core.domain.StatsReport
import com.ffmathy.pooparazzi.core.format.Formatters
import com.ffmathy.pooparazzi.core.ui.tokens.EventPalette
import com.ffmathy.pooparazzi.core.ui.tokens.LocalXPalette
import com.ffmathy.pooparazzi.phone.R
import com.ffmathy.pooparazzi.phone.ui.home.LARGE_FONT_SCALE
import java.time.LocalDate
import kotlin.math.max
import kotlin.math.min

/** Chart geometry in dp (V1_ADDITIONS §8): a plot the width of the card's content, 112 tall. */
internal object StatisticsChartDefaults {
    val PlotHeight = 112.dp

    /** The chart's one node, for tests that press a bar. */
    const val TEST_TAG = "statistics-chart"

    /** A bar is 60 % of its slot, between 2 and 12 wide, at least 3 tall when its value is above 0, rounded at the top. */
    const val BAR_FRACTION = 0.6f
    const val BAR_MIN_WIDTH = 2f
    const val BAR_MAX_WIDTH = 12f
    const val BAR_MIN_HEIGHT = 3f
    const val BAR_RADIUS = 3f

    /** A counted day with a value of 0: a 2 dp mark on the baseline (a gap has no mark at all). */
    const val ZERO_HEIGHT = 2f

    /** The seam between two stacked parts, in the card's colour. */
    const val SEAM_WIDTH = 1f

    /** Each stacked part after the first is its row's strong colour blended this far toward the card. */
    val PART_BLEND = listOf(0f, 0.4f, 0.6f, 0.75f)

    const val HAIRLINE = 1f

    /** The range's average (dashed), over a halo that knocks out the bars beneath. */
    const val LINE_WIDTH = 2f
    const val HALO_WIDTH = 4f
    const val DASH_ON = 6f
    const val DASH_OFF = 4f

    /** While a bar is pressed or hovered, the other bars fade to this alpha, over a 1 dp guide through its slot. */
    const val FADED_ALPHA = 0.35f
    const val GUIDE_WIDTH = 1f

    val SwatchWidth = 20.dp
    val SwatchHeight = 12.dp
    val PartSwatch = 12.dp
    const val SWATCH_RADIUS = 3f
}

/** The event colour of [metric]'s chart and row icon: a mark colour, never text. */
internal fun metricStrong(metric: StatsMetric, events: EventPalette): Color = when (metric) {
    StatsMetric.FEEDS -> events.feed.strong
    StatsMetric.PEE -> events.pee.strong
    StatsMetric.POOP -> events.poop.strong
    StatsMetric.SLEEP -> events.sleep.strong
}

/** The fills of [count] stacked parts, bottom up: [strong], then blended toward [card] by [StatisticsChartDefaults.PART_BLEND]. */
internal fun partFills(strong: Color, card: Color, count: Int): List<Color> =
    List(count) { lerp(strong, card, StatisticsChartDefaults.PART_BLEND[it]) }

/**
 * The open row's stacked bar chart of [chart] (V1_ADDITIONS §8): the scale label over a decorative hairline, the plot (bars
 * stacking their parts in shades of the metric's strong colour, 2 dp marks for real zeros, nothing for gaps, grey bars
 * for days unlike the others, which the average leaves out; the range's average dashed), the first and last dates, the parts with their
 * averages, the legend, the unusual-days note and the gaps note. TalkBack hears one summary instead ([chartSpoken]). With nothing counted it is just "Nothing logged on these days.".
 *
 * Pressing a bar, dragging across the plot or hovering it with a mouse picks the bar under the pointer: the others fade,
 * a guide marks its slot, its day and value ([barReadout]) replace the first and last dates, under it, and the parts'
 * legend shows its values. The pick stays after a tap, until the same bar is tapped again; a mouse leaving the plot or a vertical scroll clears it.
 */
@Composable
internal fun StatisticsChart(chart: StatsChart, report: StatsReport, today: LocalDate, formatters: Formatters, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    if (chart.isEmpty) {
        Text(
            stringResource(R.string.statistics_chart_empty),
            style = MaterialTheme.typography.bodyMedium,
            color = colors.onSurfaceVariant,
            modifier = modifier.padding(vertical = 8.dp),
        )
        return
    }
    val summary = chartSpoken(chart, report, today, formatters)
    // Colours are read here, never inside the Canvas (as in HistoryRibbon).
    val strong = metricStrong(chart.metric, LocalXPalette.current.events)
    // A day unlike the others: drawn, but grey, as it is left out of the average.
    val unusual = colors.outline
    val card = colors.surfaceContainer
    val fills = partFills(strong, card, chart.parts.size)
    val hairline = colors.outlineVariant
    val rangeLine = colors.onSurfaceVariant
    val labelStyle = MaterialTheme.typography.labelSmall
    val year = showsYear(chart.from, chart.to, today)
    // A new chart (another row or range) starts with nothing picked.
    val selection = remember(chart) { mutableStateOf<Int?>(null) }
    val selected = selection.value
    val readout = selected?.let { barReadout(chart.bars[it], chart, year, formatters) }
    Column(modifier.fillMaxWidth().testTag(StatisticsChartDefaults.TEST_TAG).clearAndSetSemantics { contentDescription = summary }) {
        Text(scaleLabel(chart, formatters), style = labelStyle, color = colors.onSurfaceVariant)
        Spacer(Modifier.height(2.dp))
        Canvas(
            Modifier
                .fillMaxWidth()
                .height(StatisticsChartDefaults.PlotHeight)
                .barPicking(chart.bars.size, selection),
        ) {
            plot(chart, fills = fills, unusual = unusual, card = card, hairline = hairline, rangeColor = rangeLine, selected = selected)
        }
        Spacer(Modifier.height(4.dp))
        Box(Modifier.fillMaxWidth()) {
            // The dates keep their place while the readout shows, so the chart does not move.
            Dates(chart, year, formatters, Modifier.alpha(if (readout == null) 1f else 0f))
            if (readout != null) {
                Text(
                    readout,
                    style = labelStyle,
                    color = colors.onSurface,
                    maxLines = 2,
                    modifier = Modifier.underBar(selected, chart.bars.size),
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Parts(chart, fills, selected?.let { chart.bars[it] }, formatters)
        Spacer(Modifier.height(8.dp))
        Legend(chart, report, rangeColor = rangeLine, unusualColor = unusual)
        if (chart.unusualDays > 0) {
            Text(
                stringResource(R.string.statistics_unusual_note),
                style = MaterialTheme.typography.bodySmall,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp),
            )
        }
        if (chart.gapDays > 0) {
            Text(
                gapsNote(chart.metric),
                style = MaterialTheme.typography.bodySmall,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp),
            )
        }
    }
}

/** The first and last dates under the plot (one date for a one-day window). */
@Composable
private fun Dates(chart: StatsChart, year: Boolean, formatters: Formatters, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    val labelStyle = MaterialTheme.typography.labelSmall
    Row(modifier.fillMaxWidth()) {
        Text(
            visibleDate(chart.from, year, formatters),
            style = labelStyle,
            color = colors.onSurfaceVariant,
            maxLines = 2,
            modifier = Modifier.weight(1f),
        )
        if (chart.to != chart.from) {
            Text(
                visibleDate(chart.to, year, formatters),
                style = labelStyle,
                color = colors.onSurfaceVariant,
                maxLines = 2,
                textAlign = TextAlign.End,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

/** The bar whose slot holds [x] on a plot [width] wide with [count] bars. */
private fun barAt(x: Float, width: Int, count: Int): Int = (x / width * count).toInt().coerceIn(0, count - 1)

/**
 * Picks a bar of [count] with the pointer: a touch picks the bar under it and follows a horizontal drag (a vertical
 * drag is left to the scrolling column, and clears the pick); a tap on the picked bar clears it. A mouse or stylus
 * picks the bar it hovers, and clears it as it leaves.
 */
private fun Modifier.barPicking(count: Int, selection: MutableState<Int?>): Modifier {
    fun onSelect(index: Int?) {
        selection.value = index
    }
    return this
        .pointerInput(count, selection) {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false)
                val before = selection.value
                val index = barAt(down.position.x, size.width, count)
                onSelect(index)
                val drag = awaitHorizontalTouchSlopOrCancellation(down.id) { change, _ ->
                    change.consume()
                    onSelect(barAt(change.position.x, size.width, count))
                }
                if (drag != null) {
                    horizontalDrag(drag.id) { change ->
                        change.consume()
                        onSelect(barAt(change.position.x, size.width, count))
                    }
                } else if (currentEvent.changes.any { it.pressed }) {
                    onSelect(null) // the column is scrolling
                } else if (before == index && down.type == PointerType.Touch) {
                    onSelect(null) // a second tap on the picked bar
                }
            }
        }
        .pointerInput(count, selection) {
            awaitPointerEventScope {
                while (true) {
                    val event = awaitPointerEvent()
                    val change = event.changes.firstOrNull() ?: continue
                    if (change.type != PointerType.Mouse && change.type != PointerType.Stylus) continue
                    when (event.type) {
                        PointerEventType.Enter, PointerEventType.Move -> onSelect(barAt(change.position.x, size.width, count))
                        PointerEventType.Exit -> onSelect(null)
                    }
                }
            }
        }
}

/** Places the readout centred under bar [index] of [count], kept inside the row. */
private fun Modifier.underBar(index: Int, count: Int): Modifier = layout { measurable, constraints ->
    val placeable = measurable.measure(constraints.copy(minWidth = 0))
    val width = constraints.maxWidth
    val centre = (index + 0.5f) * width / count
    val x = (centre - placeable.width / 2f).toInt().coerceIn(0, maxOf(0, width - placeable.width))
    layout(width, placeable.height) { placeable.place(x, 0) }
}

/**
 * Hairline, the stacked bars and zero marks, then the dashed average line (V1_ADDITIONS §8.4). Each bar stacks its
 * parts from the bottom (a 1 dp seam in the card colour between two), rounded at the top; a bar of only unusual days is
 * whole and grey. With a [selected] bar, a guide through its slot and the other bars faded.
 */
private fun DrawScope.plot(
    chart: StatsChart,
    fills: List<Color>,
    unusual: Color,
    card: Color,
    hairline: Color,
    rangeColor: Color,
    selected: Int?,
) {
    val d = density
    val height = size.height
    val slot = size.width / chart.bars.size
    val barWidth = (slot * StatisticsChartDefaults.BAR_FRACTION)
        .coerceIn(StatisticsChartDefaults.BAR_MIN_WIDTH * d, StatisticsChartDefaults.BAR_MAX_WIDTH * d)
    val radius = min(StatisticsChartDefaults.BAR_RADIUS * d, barWidth / 2)
    fun y(value: Double): Float = height - (value / chart.top).toFloat() * height

    drawRect(hairline, topLeft = Offset.Zero, size = Size(size.width, StatisticsChartDefaults.HAIRLINE * d))

    if (selected != null) {
        val x = (selected + 0.5f) * slot
        drawLine(rangeColor, Offset(x, 0f), Offset(x, height), strokeWidth = StatisticsChartDefaults.GUIDE_WIDTH * d)
    }

    chart.bars.forEachIndexed { index, stat ->
        val value = stat.value ?: return@forEachIndexed
        val alpha = if (selected == null || selected == index) 1f else StatisticsChartDefaults.FADED_ALPHA
        val left = (index + 0.5f) * slot - barWidth / 2
        if (value <= 0.0) {
            val zero = StatisticsChartDefaults.ZERO_HEIGHT * d
            drawRect(if (stat.unusual) unusual else fills.first(), topLeft = Offset(left, height - zero), size = Size(barWidth, zero), alpha = alpha)
            return@forEachIndexed
        }
        val barHeight = max((value / chart.top).toFloat() * height, StatisticsChartDefaults.BAR_MIN_HEIGHT * d)
        val top = height - barHeight
        // The bar's outline, rounded at the top; its parts are drawn clipped to it.
        val shape = Path().apply {
            addRoundRect(
                RoundRect(
                    left = left,
                    top = top,
                    right = left + barWidth,
                    bottom = height,
                    topLeftCornerRadius = CornerRadius(radius),
                    topRightCornerRadius = CornerRadius(radius),
                ),
            )
        }
        if (stat.unusual) {
            drawPath(shape, unusual, alpha = alpha)
            return@forEachIndexed
        }
        clipPath(shape) {
            // Scaled so the parts fill the drawn bar exactly, even when its minimum height lifts it.
            val scale = barHeight / value
            var bottom = height
            chart.parts.forEachIndexed { p, part ->
                val partHeight = ((stat.partValue(part) ?: 0.0) * scale).toFloat()
                if (partHeight <= 0f) return@forEachIndexed
                drawRect(fills[p], topLeft = Offset(left, bottom - partHeight), size = Size(barWidth, partHeight), alpha = alpha)
                if (bottom < height) {
                    drawRect(card, topLeft = Offset(left, bottom - StatisticsChartDefaults.SEAM_WIDTH * d / 2), size = Size(barWidth, StatisticsChartDefaults.SEAM_WIDTH * d), alpha = alpha)
                }
                bottom -= partHeight
            }
        }
    }

    chart.rangeLine?.let { value ->
        val at = y(value)
        val dashes = PathEffect.dashPathEffect(floatArrayOf(StatisticsChartDefaults.DASH_ON * d, StatisticsChartDefaults.DASH_OFF * d))
        drawLine(card, Offset(0f, at), Offset(size.width, at), strokeWidth = StatisticsChartDefaults.HALO_WIDTH * d, pathEffect = dashes)
        drawLine(rangeColor, Offset(0f, at), Offset(size.width, at), strokeWidth = StatisticsChartDefaults.LINE_WIDTH * d, pathEffect = dashes)
    }
}

/**
 * The stacked parts, bottom part first: a swatch of its fill and "Breast 5.1" (its average per day), or with a picked
 * [bar] that bar's value of it ("Breast 4"). They wrap onto more lines as needed.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Parts(chart: StatsChart, fills: List<Color>, bar: StatsBar?, formatters: Formatters) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        chart.parts.forEachIndexed { p, part ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Canvas(Modifier.size(StatisticsChartDefaults.PartSwatch)) {
                    drawRoundRect(fills[p], cornerRadius = CornerRadius(StatisticsChartDefaults.SWATCH_RADIUS * density))
                }
                Spacer(Modifier.width(6.dp))
                Text(
                    partLegend(part, chart, bar, formatters),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

/**
 * The range ("Last 30 days", a dashed line), "Unusual day" (a grey bar) when there are any, and "Each bar is 7 days"
 * for bars of several days: in a row, or stacked from 130 % font.
 */
@Composable
private fun Legend(chart: StatsChart, report: StatsReport, rangeColor: Color, unusualColor: Color) {
    val showBins = chart.binDays > 1
    val stacked = LocalDensity.current.fontScale >= LARGE_FONT_SCALE
    val content: @Composable () -> Unit = {
        LegendItem(rangeLabel(report.range)) {
            Canvas(Modifier.size(StatisticsChartDefaults.SwatchWidth, StatisticsChartDefaults.SwatchHeight)) {
                val y = size.height / 2
                val dashes = PathEffect.dashPathEffect(
                    floatArrayOf(StatisticsChartDefaults.DASH_ON * density, StatisticsChartDefaults.DASH_OFF * density),
                )
                drawLine(rangeColor, Offset(0f, y), Offset(size.width, y), strokeWidth = StatisticsChartDefaults.LINE_WIDTH * density, pathEffect = dashes)
            }
        }
        if (chart.unusualDays > 0) {
            LegendItem(stringResource(R.string.statistics_unusual_legend)) {
                Canvas(Modifier.size(StatisticsChartDefaults.SwatchWidth, StatisticsChartDefaults.SwatchHeight)) {
                    val width = StatisticsChartDefaults.BAR_MAX_WIDTH * density
                    drawRoundRect(
                        unusualColor,
                        topLeft = Offset((size.width - width) / 2, 0f),
                        size = Size(width, size.height),
                        cornerRadius = CornerRadius(StatisticsChartDefaults.SWATCH_RADIUS * density),
                    )
                }
            }
        }
        if (showBins) {
            Text(
                pluralStringResource(R.plurals.statistics_bar_days, chart.binDays, chart.binDays),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
    if (stacked) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) { content() }
    } else {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) { content() }
    }
}

/** A 20 × 12 swatch, 6, then the label (labelSmall onSurfaceVariant). */
@Composable
private fun LegendItem(label: String, swatch: @Composable () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        swatch()
        Spacer(Modifier.width(6.dp))
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
