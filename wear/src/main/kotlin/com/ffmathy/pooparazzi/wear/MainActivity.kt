package com.ffmathy.pooparazzi.wear

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.wear.ambient.AmbientLifecycleObserver
import androidx.wear.compose.foundation.AmbientModeManager
import androidx.wear.compose.foundation.LocalAmbientModeManager
import androidx.wear.compose.foundation.rememberAmbientModeManager
import androidx.wear.compose.material3.AppScaffold
import com.ffmathy.pooparazzi.core.Core
import com.ffmathy.pooparazzi.wear.ongoing.NotificationPermissionRequest
import com.ffmathy.pooparazzi.wear.state.MainMode
import com.ffmathy.pooparazzi.wear.theme.AmbientSupport
import com.ffmathy.pooparazzi.wear.theme.WearableAmbientModeManager
import com.ffmathy.pooparazzi.wear.theme.XWearTheme
import com.ffmathy.pooparazzi.wear.ui.XTimeText
import com.ffmathy.pooparazzi.wear.ui.LocalBabyTimeText
import com.ffmathy.pooparazzi.wear.ui.babyLabelOrNull
import com.ffmathy.pooparazzi.wear.ui.rememberBabyTimeText
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * The watch app's only activity: Material 3 for Wear in the fixed dark theme, the system TimeText and the
 * navigation graph. External entry points (the Tile, complications, the Ongoing Activity) pass [EXTRA_OPEN] (and
 * [EXTRA_ENTRY_ID]).
 */
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels { MainViewModel.Factory }
    private val deepLinks = MutableStateFlow<WearDeepLink?>(null)

    /** Constant for the process, so the composition below always takes the same branch. */
    private val ambientSupport = AmbientSupport.detect()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Core.init(applicationContext)
        if (savedInstanceState == null) deepLinks.value = deepLinkOf(intent)
        // Wear OS 3–5: always-on through the wearable library's observer, registered while the activity is created.
        val wearableAmbient = if (ambientSupport == AmbientSupport.WEARABLE_LIBRARY) {
            WearableAmbientModeManager().also { lifecycle.addObserver(AmbientLifecycleObserver(this, it)) }
        } else {
            null
        }
        setContent {
            // Only Wear OS 6+ has the Wear SDK ambient service that rememberAmbientModeManager() needs (it throws
            // NoClassDefFoundError elsewhere); every screen handles a missing manager as "interactive".
            val ambient: AmbientModeManager? = when (ambientSupport) {
                AmbientSupport.WEAR_SDK -> rememberAmbientModeManager()
                AmbientSupport.WEARABLE_LIBRARY -> wearableAmbient
                AmbientSupport.NONE -> null
            }
            CompositionLocalProvider(LocalAmbientModeManager provides ambient) {
                XWearTheme {
                    val main by viewModel.main.collectAsStateWithLifecycle()
                    // Every screen names the current baby in the time text when there are two or more (Main sets its own).
                    val babyTime = rememberBabyTimeText(babyLabelOrNull(main.babies, main.babyId))
                    CompositionLocalProvider(LocalBabyTimeText provides babyTime) {
                        AppScaffold(timeText = { XTimeText() }) {
                            WearNavHost(
                                viewModel = viewModel,
                                deepLinks = deepLinks,
                                onDeepLinkHandled = { deepLinks.value = null },
                            )
                        }
                    }
                    NotificationPermissionRequest(timerRunning = main.mode != MainMode.IDLE)
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // The phone's changes the sync listener was not woken for, and this watch's writes that have not reached the
        // Data Layer yet (a push that failed, or one left behind when the process was frozen).
        Core.init(applicationContext).catchUp()
    }

    override fun onStop() {
        super.onStop()
        // Left with Logged open: its window stops with the screen, so the log is registered as it stands, and a feed
        // or diaper ends the sleep now rather than when the app is next opened (or never).
        viewModel.closeLogged()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        deepLinkOf(intent)?.let { deepLinks.value = it }
    }

    companion object {
        /** One of [OPEN_MAIN], [OPEN_FEED_TYPE], [OPEN_DIAPER], [OPEN_LOGGED], [OPEN_SLEEP_START]. */
        const val EXTRA_OPEN = "com.ffmathy.pooparazzi.wear.extra.OPEN"

        /** The entry for [OPEN_LOGGED], or the sleep for [OPEN_SLEEP_START]. */
        const val EXTRA_ENTRY_ID = "com.ffmathy.pooparazzi.wear.extra.ENTRY_ID"

        /** Main, closing any picker (complications, the Ongoing Activity). */
        const val OPEN_MAIN = "main"
        const val OPEN_FEED_TYPE = "feed_type"
        const val OPEN_DIAPER = "diaper"

        /** "End feed" of an older tile (when breastfeeds were timed): opens Main now. */
        private const val LEGACY_OPEN_END_FEED = "end_feed"
        const val OPEN_LOGGED = "logged"

        /** Time for the start of the running sleep [EXTRA_ENTRY_ID] (the Tile's background while asleep). */
        const val OPEN_SLEEP_START = "change_sleep_start"

        /** Today, which the watch no longer has (history is on the phone): opens Main. */
        private const val LEGACY_OPEN_TODAY = "today"

        /** An intent that opens the app at [open] (and, for [OPEN_LOGGED], the Logged screen of [entryId]). */
        fun intent(context: Context, open: String, entryId: String? = null): Intent =
            Intent(context, MainActivity::class.java)
                .putExtra(EXTRA_OPEN, open)
                .apply { if (entryId != null) putExtra(EXTRA_ENTRY_ID, entryId) }

        internal fun deepLinkOf(intent: Intent?): WearDeepLink? = when (intent?.getStringExtra(EXTRA_OPEN)) {
            OPEN_MAIN -> WearDeepLink.Main
            OPEN_FEED_TYPE -> WearDeepLink.FeedType
            OPEN_DIAPER -> WearDeepLink.Diaper
            LEGACY_OPEN_END_FEED -> WearDeepLink.Main
            LEGACY_OPEN_TODAY -> WearDeepLink.Main
            OPEN_LOGGED -> intent.getStringExtra(EXTRA_ENTRY_ID)?.let { WearDeepLink.Logged(it) }
            OPEN_SLEEP_START -> intent.getStringExtra(EXTRA_ENTRY_ID)?.let { WearDeepLink.SleepStart(it) } ?: WearDeepLink.Main
            else -> null
        }
    }
}
