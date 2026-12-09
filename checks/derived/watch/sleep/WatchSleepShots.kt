// ail-derived-from: WatchSleep@a157ad0453af0acb
package com.ffmathy.pooparazzi.checks

import org.junit.After
import org.junit.Rule
import org.junit.rules.TestName

/**
 * WatchSleep's derived check: every scenario is played by the end-to-end check
 * WatchSleepChecks (checks/e2e/watch/sleep/WatchSleepChecks.kt) against the real
 * watch app. This class adds one thing: after each scenario it pictures the
 * watch's screen, into AIL_SHOTS_DIR, named after the scenario.
 */
class WatchSleepShots : WatchSleepChecks() {

    @get:Rule
    val testName = TestName()

    @After
    fun pictureTheScenario() {
        val name = testName.methodName
            .lowercase()
            .replace(Regex("[^a-z0-9]+"), "-")
            .trim('-')
        pictureTheScreen(name)
    }
}
