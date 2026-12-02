// ail-derived-from: StatisticsChart@b9024d40496b5790
package com.ffmathy.pooparazzi.checks

import org.junit.After
import org.junit.Rule
import org.junit.rules.TestName

/**
 * The derived check for StatisticsChart. It plays every scenario through the
 * end-to-end check StatisticsChartChecks, against the real phone app.
 * After each scenario it pictures the screen the scenario ends on, into
 * AIL_SHOTS_DIR, named after the scenario:
 * - "the open row's chart" -> the-open-row-s-chart.png
 * - "pressing a bar shows its day, value and kinds" -> pressing-a-bar-shows-its-day-value-and-kinds.png
 * - "Feeds' chart stacks the feed types" -> feeds-chart-stacks-the-feed-types.png
 * - "Sleep's chart stacks night and day" -> sleep-s-chart-stacks-night-and-day.png
 * - "an unusual day is grey and left out of the average" -> an-unusual-day-is-grey-and-left-out-of-the-average.png
 */
class StatisticsChartShots : StatisticsChartChecks() {

    @get:Rule
    val shotName = TestName()

    @After
    fun pictureTheScenario() {
        val name = shotName.methodName
            .lowercase()
            .replace(Regex("[^a-z0-9]+"), "-")
            .trim('-')
        pictureTheScreen(name)
    }
}
