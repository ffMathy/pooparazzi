// ail-derived-from: WatchTime@e02e8e8d7e215ee7
package com.ffmathy.pooparazzi.checks

import org.junit.After
import org.junit.Rule
import org.junit.rules.TestName

/**
 * WatchTime's derived check: every scenario is played by the end-to-end check
 * (checks/e2e/watch/time/WatchTimeChecks.kt) against the real watch app.
 * This class only pictures the screen each scenario ends on.
 */
class WatchTimeShots : WatchTimeChecks() {

    @get:Rule
    val testName = TestName()

    @After
    fun pictureTheEnd() {
        val shotName = testName.methodName
            .lowercase()
            .replace(Regex("[^a-z0-9]+"), "-")
            .trim('-')
        pictureTheScreen(shotName)
    }
}
