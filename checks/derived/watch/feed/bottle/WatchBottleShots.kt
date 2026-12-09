// ail-derived-from: WatchBottle@b743688568a924c4
package com.ffmathy.pooparazzi.checks

import org.junit.After
import org.junit.Rule
import org.junit.rules.TestName

/**
 * WatchBottle's derived check: every scenario of WatchBottleChecks
 * (checks/e2e/watch/feed/bottle/WatchBottleChecks.kt), played against the real
 * watch app. Each one ends by picturing the watch's screen into AIL_SHOTS_DIR.
 */
class WatchBottleShots : WatchBottleChecks() {

    @get:Rule
    val watchBottleShotName = TestName()

    @After
    fun pictureWatchBottleScenario() {
        val name = watchBottleShotName.methodName
            .lowercase()
            .replace(Regex("[^a-z0-9]+"), "-")
        pictureTheScreen(name)
    }
}
