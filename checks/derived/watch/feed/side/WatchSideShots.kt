// ail-derived-from: WatchSide@aa2ef4ab5a4244d6
package com.ffmathy.pooparazzi.checks

import org.junit.After
import org.junit.Rule
import org.junit.rules.TestName

/**
 * WatchSide's derived check: every scenario is played by the end-to-end check
 * WatchSideChecks (checks/e2e/watch/feed/side/WatchSideChecks.kt) against the
 * real watch app. This class only pictures the screen each scenario ends on.
 */
class WatchSideShots : WatchSideChecks() {

    @get:Rule
    val testName = TestName()

    @After
    fun pictureTheScenario() {
        pictureTheScreen(shotName(testName.methodName))
    }

    private fun shotName(title: String): String =
        title.lowercase().replace(Regex("[^a-z0-9]+"), "-")
}
