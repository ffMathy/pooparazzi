// ail-derived-from: StatisticsChart@a7ff773cc23dda1b
package com.ffmathy.pooparazzi.checks

import org.junit.After
import org.junit.Rule
import org.junit.rules.TestName

/**
 * The derived check for StatisticsChart.
 *
 * Every scenario is played by the end-to-end check it extends
 * (checks/e2e/statistics-screen/statistics-chart/StatisticsChartChecks.kt), one test each:
 * - `the open row's chart`
 * - `pressing a point shows its day, value and kinds`
 * - `Feeds' chart stacks the feed types`
 * - `Sleep's chart stacks night and day`
 * - `an unusual day is grey and left out of the average`
 *
 * This class only pictures the screen each scenario ends on, into AIL_SHOTS_DIR.
 */
class StatisticsChartShots : StatisticsChartChecks() {

    @get:Rule
    val testName = TestName()

    @After
    fun pictureTheScenario() {
        pictureTheScreen(shotName(testName.methodName))
    }

    private fun shotName(title: String): String =
        title.lowercase()
            .replace(Regex("[^a-z0-9]+"), "-")
            .trim('-')
}
