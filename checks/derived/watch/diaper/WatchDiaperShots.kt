// ail-derived-from: WatchDiaper@68977f60b9c9a354
package com.ffmathy.pooparazzi.checks

import org.junit.After
import org.junit.Rule
import org.junit.rules.TestName

/**
 * WatchDiaper's derived check: every scenario is played by the end-to-end
 * check WatchDiaperChecks (checks/e2e/watch/diaper/WatchDiaperChecks.kt)
 * against the real watch app. This class adds only the picture of the
 * screen each scenario ends on.
 */
class WatchDiaperShots : WatchDiaperChecks() {

    @get:Rule
    val testName = TestName()

    @After
    fun pictureTheEnd() {
        pictureTheScreen(shotName(testName.methodName))
    }

    private fun shotName(title: String): String =
        title.lowercase().replace(Regex("[^a-z0-9]+"), "-")
}
