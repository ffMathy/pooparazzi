// ail-derived-from: StatisticsChart@afbb94671d726a00
package com.ffmathy.pooparazzi.checks

import org.junit.After
import org.junit.Rule
import org.junit.rules.TestName

/**
 * StatisticsChart's derived check: every scenario is played by the end-to-end check
 * (checks/e2e/statistics-screen/statistics-chart/StatisticsChartChecks.kt) against the real app.
 * This class only pictures the screen each scenario ends on, into AIL_SHOTS_DIR.
 */
class StatisticsChartShots : StatisticsChartChecks() {

    @get:Rule
    val shotName = TestName()

    @After
    fun pictureTheEnd() {
        pictureTheScreen(shotName.methodName.lowercase().replace(Regex("[^a-z0-9]+"), "-"))
    }
}
