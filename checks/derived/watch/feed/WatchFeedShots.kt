// ail-derived-from: WatchFeed@948f0c67ff488b60
package com.ffmathy.pooparazzi.checks

import org.junit.After
import org.junit.Rule
import org.junit.rules.TestName

/**
 * WatchFeed's derived check. It plays every scenario of WatchFeedChecks
 * (checks/e2e/watch/feed/WatchFeedChecks.kt) against the real watch app.
 * After each scenario it pictures the screen that scenario ends on, named
 * after the scenario's title.
 */
class WatchFeedShots : WatchFeedChecks() {

    @get:Rule
    val testName = TestName()

    @After
    fun pictureTheScenario() {
        pictureTheScreen(
            testName.methodName
                .lowercase()
                .replace(Regex("[^a-z0-9]+"), "-")
        )
    }
}
