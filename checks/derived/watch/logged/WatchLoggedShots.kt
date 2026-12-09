// ail-derived-from: WatchLogged@cc54549c686bdb40
package com.ffmathy.pooparazzi.checks

import org.junit.After
import org.junit.Rule
import org.junit.rules.TestName

/**
 * WatchLogged's derived check: every scenario of the end-to-end check
 * (checks/e2e/watch/logged/WatchLoggedChecks.kt), played against the real watch app,
 * each ending with a picture of the screen the scenario ends on.
 *
 * - "logged closes after five seconds" → logged-closes-after-five-seconds.png
 * - "logged ignores taps for its first second" → logged-ignores-taps-for-its-first-second.png
 * - "tapping the background closes logged" → tapping-the-background-closes-logged.png
 * - "undo takes a watch log back" → undo-takes-a-watch-log-back.png
 * - "undoing a wake-up resumes the sleep" → undoing-a-wake-up-resumes-the-sleep.png
 * - "a feed during a sleep wakes the baby too" → a-feed-during-a-sleep-wakes-the-baby-too.png
 * - "undoing a feed during a sleep leaves the sleep running" → undoing-a-feed-during-a-sleep-leaves-the-sleep-running.png
 * - "a log within a minute of falling asleep cancels the sleep" → a-log-within-a-minute-of-falling-asleep-cancels-the-sleep.png
 * - "logged says the log is kept on the watch" → logged-says-the-log-is-kept-on-the-watch.png
 */
class WatchLoggedShots : WatchLoggedChecks() {

    @get:Rule
    val watchLoggedShotName = TestName()

    @After
    fun pictureWatchLoggedScenario() {
        pictureTheScreen(
            watchLoggedShotName.methodName
                .lowercase()
                .replace(Regex("[^a-z0-9]+"), "-")
                .trim('-')
        )
    }
}
