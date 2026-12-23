package com.ffmathy.pooparazzi.wear.state

import androidx.compose.runtime.Immutable
import com.ffmathy.pooparazzi.core.domain.Forecast
import com.ffmathy.pooparazzi.core.domain.Summary
import com.ffmathy.pooparazzi.core.domain.forecast
import com.ffmathy.pooparazzi.core.model.Baby
import com.ffmathy.pooparazzi.core.model.BottleContents
import com.ffmathy.pooparazzi.core.model.Breast
import com.ffmathy.pooparazzi.core.model.BreastSide
import com.ffmathy.pooparazzi.core.model.Entry
import com.ffmathy.pooparazzi.core.model.PoopColor
import com.ffmathy.pooparazzi.core.model.PoopTexture
import com.ffmathy.pooparazzi.core.sync.SyncStatus
import com.ffmathy.pooparazzi.wear.glance.WatchGlance
import java.time.ZoneId

/** What Main leads with (DESIGN_SPEC §3.5.1–2, V1_ADDITIONS §2.2). Only a sleep runs: feeds are instants. */
enum class MainMode { IDLE, ASLEEP }

/** The guard word shown after a rejected toggle (DESIGN_SPEC §3.5.2, §4.4). */
enum class GuardKind { ALREADY_ASLEEP, ALREADY_AWAKE }

/** Which control shows the guard: the sleep toggle (the EdgeButton). */
enum class GuardTarget { SLEEP_TOGGLE }

/** A visible guard: shown on [target] until [untilMillis] (2 s, DESIGN_SPEC §5.12). */
@Immutable
data class Guard(val kind: GuardKind, val target: GuardTarget, val untilMillis: Long)

/**
 * Main (W1/W2). Domain values only: the screen formats them with the shared
 * formatters, so the ViewModel stays free of resources.
 *
 * @property now minute-resolution "now" used for every duration on the screen.
 * @property lastSleep the most recent completed sleep ("Awake … since 13:27").
 * @property babies the babies, in order (from the phone's settings); the screens label them (`LabelFormatter.baby`).
 * @property babyId the watch's current baby, the one the entries above are for and every tap logs for.
 */
@Immutable
data class MainUiState(
    val now: Long,
    val zone: ZoneId,
    val loaded: Boolean,
    val lastFeed: Entry?,
    val lastDiaper: Entry?,
    val runningSleep: Entry?,
    val lastSleep: Entry?,
    val guard: Guard?,
    val sync: SyncStatus,
    val babies: List<Baby> = listOf(Baby(Baby.FIRST_ID)),
    val babyId: String = Baby.FIRST_ID,
    /** What the past week expects next (V1_ADDITIONS §9): the wake-up or next sleep, the next feed and poop. */
    val forecast: Forecast = Forecast.NONE,
) {
    /** What Main shows, the same model the Tile is built from. */
    val glance: WatchGlance get() = WatchGlance(now, zone, baby.name, lastFeed, lastDiaper, runningSleep, forecast, lastSleep)

    val mode: MainMode
        get() = if (runningSleep != null) MainMode.ASLEEP else MainMode.IDLE

    /** The guard on the sleep toggle, if one is showing. */
    val sleepGuard: GuardKind? get() = guard?.takeIf { it.target == GuardTarget.SLEEP_TOGGLE }?.kind

    /** The current baby: the one with [babyId], else the first (as `Settings.selectedBaby`). */
    val baby: Baby get() = babies.firstOrNull { it.id == babyId } ?: babies.firstOrNull() ?: Baby(Baby.FIRST_ID)

    /**
     * Two or more babies: every screen names the current one in its time text and Main offers the baby picker
     * (BABIES_AND_BACKUP §2.5). With one baby the watch looks exactly as before.
     */
    val hasSeveralBabies: Boolean get() = babies.size > 1

    companion object {
        fun from(summary: Summary, guard: Guard?, sync: SyncStatus, babies: List<Baby> = listOf(Baby(Baby.FIRST_ID)), babyId: String = Baby.FIRST_ID) = MainUiState(
            now = summary.now,
            zone = summary.zone,
            loaded = true,
            lastFeed = summary.lastFeed,
            lastDiaper = summary.lastDiaper,
            runningSleep = summary.runningSleep,
            lastSleep = summary.lastSleep,
            guard = guard?.takeIf { it.untilMillis > summary.now },
            sync = sync,
            babies = babies,
            babyId = babyId,
            forecast = forecast(summary, (babies.firstOrNull { it.id == babyId } ?: babies.firstOrNull())?.born),
        )

        /** Before the first database read. */
        fun loading(now: Long, zone: ZoneId) = MainUiState(
            now = now, zone = zone, loaded = false, lastFeed = null, lastDiaper = null, runningSleep = null,
            lastSleep = null, guard = null, sync = SyncStatus.Unavailable,
        )
    }
}

/** The Time screen's title, which also gives the time its event colour. */
enum class TimeTitle { FEED, DIAPER, SLEEP_STARTED, WOKE_UP }

/**
 * The Time screen (W4), opened from Logged (tap its time, or turn the crown there), or for a running sleep's start
 * from Main (its "Asleep" title, or the crown) and the Tile (its background while a sleep runs): the entry's time, as
 * whole minutes from [base] (the time Logged shows), between [minOffset] and [maxOffset] (never in the future, never
 * past the sleep's start or end, and never onto another sleep). The crown moves it by a minute per step, the buttons by 5; nothing is applied until Done.
 * It is the only way to move a watch log's time: the pickers log at the time of the Feed or Diaper tap.
 */
@Immutable
data class TimeDraft(
    val title: TimeTitle,
    val base: Long,
    val zone: ZoneId,
    val offsetMinutes: Int = 0,
    val minOffset: Int = -MAX_SHIFT_MINUTES,
    val maxOffset: Int = 0,
) {
    val at: Long get() = base + offsetMinutes * MINUTE_MILLIS

    /** [offsetMinutes] moved by [minutes], kept within the limits. */
    fun shiftedBy(minutes: Int): TimeDraft = copy(offsetMinutes = (offsetMinutes + minutes).coerceIn(minOffset, maxOffset))
}

/** How far the Time screen moves a time: 12 hours either way. */
const val MAX_SHIFT_MINUTES = com.ffmathy.pooparazzi.core.ail.timing.timeshift.MAX_SHIFT_MINUTES

/** The Time screen buttons' step; the crown moves a minute per step. */
const val TIME_BUTTON_STEP_MINUTES = 5

/**
 * A tap that would clear a contents, amount, colour or texture choice made less than this long ago is ignored, so a
 * double tap on an option leaves it selected (DESIGN_SPEC §5.9).
 */
const val CLEAR_GUARD_MILLIS = 500L

/** How far back the last bottle's amount is looked for, to centre the Bottle screen's amount chips on. */
const val QUICK_DAYS = 7

private const val MINUTE_MILLIS = 60_000L

/**
 * The Feed type screen: the time stamped on the Feed tap, which the feed is logged at (on this screen, or on Side and
 * Bottle). It is moved afterwards, from Logged (the Time screen).
 */
@Immutable
data class FeedDraft(val stamp: Long, val zone: ZoneId)

/**
 * The Side screen after Breast on the Feed type screen: the Feed tap's stamp (the time the breast feed is logged at)
 * and the Left / Right checkboxes ticked so far, in tick order ([side] is what that order records; null = no side).
 */
@Immutable
data class SideDraft(val stamp: Long, val zone: ZoneId, val ticks: List<Breast> = emptyList()) {
    val side: BreastSide? get() = BreastSide.fromOrder(ticks)
}

/**
 * The Bottle screen after Bottle on the Feed type screen: the Feed tap's stamp (as [SideDraft]), and
 * what the bottle held and how much was given, both optional and both picked on the screen itself (null: not picked;
 * Save with neither records just the time). [lastAmountMl] is the last bottle's amount within [QUICK_DAYS], taken
 * once when Bottle is chosen: the amount chips centre on it, so they never change under a finger.
 */
@Immutable
data class BottleDraft(
    val stamp: Long,
    val zone: ZoneId,
    val contents: BottleContents? = null,
    val amountMl: Int? = null,
    val lastAmountMl: Int? = null,
)

/**
 * The Diaper screen (V1_ADDITIONS §3.2). Pee and Poop start off and are optional: nothing ticked is a plain change.
 * Colour and texture are picked on the screen while Poop is on; they are kept when Poop is turned off (so an
 * accidental untick is undone by ticking it again), but only saved with Poop on.
 */
@Immutable
data class DiaperDraft(
    val stamp: Long,
    val zone: ZoneId,
    val pee: Boolean = false,
    val poop: Boolean = false,
    val color: PoopColor? = null,
    val texture: PoopTexture? = null,
)

/** What a Logged confirmation is for (DESIGN_SPEC §3.5.6, V1_ADDITIONS §2.2, §3.2). */
enum class ReceiptKind { FEED_LOGGED, DIAPER_LOGGED, SLEEP_STARTED, WOKE_UP, SLEEP_CANCELLED }

/** How Undo reverts a receipt. */
sealed interface Undo {
    /** A new entry: soft-delete it. */
    data class Delete(val id: String) : Undo

    /** An ended or discarded sleep: write the running snapshot back. */
    data class Restore(val previous: Entry) : Undo
}

/**
 * The sleep a feed or diaper logged during it ends (DESIGN_SPEC §4.4): [previous] is its running snapshot, which Undo
 * writes back; [cancelled] when it runs under a minute up to the log's time and is discarded instead ("Sleep
 * cancelled too"). While [pending], the sleep still runs: it ends only once the log is registered in full, at its
 * final time (Logged closed, after any move on Time), so a log moved back to before the sleep began leaves it running.
 */
@Immutable
data class Woke(val previous: Entry, val cancelled: Boolean = false, val pending: Boolean = false)

/**
 * A Logged confirmation with its Undo.
 *
 * @property entry the entry as written (or the existing one for a [duplicate]).
 * @property duplicate the log matched an entry within 5 s: "Already logged" (DESIGN_SPEC §4.4).
 * @property fromTile opened from the Tile's undo path: Undo and dismiss are active at once (§10.7).
 * @property serial distinguishes two otherwise equal receipts, so the 5 s window restarts on a repeat.
 * @property woke the running sleep this feed or diaper ends ("Woke up too"), once Logged closes; Undo resumes it as well.
 * @property wakes a feed or diaper just logged here, whose time decides whether it ends a sleep (moving it on Time
 *   may make it wake the baby, or no longer).
 */
@Immutable
data class Receipt(
    val kind: ReceiptKind,
    val entry: Entry,
    val undo: Undo,
    val zone: ZoneId,
    val duplicate: Boolean = false,
    val fromTile: Boolean = false,
    val serial: Long = 0,
    val woke: Woke? = null,
    val wakes: Boolean = false,
)

/** Haptics the app plays (DESIGN_SPEC §5.11), mapped onto Compose `HapticFeedbackType` by the UI. */
enum class XHaptic { CONFIRM, REJECT, TOGGLE_ON, TOGGLE_OFF, SEGMENT_TICK }

/** One-shot effects from the ViewModel: haptics and navigation that depend on a write's outcome. */
sealed interface WearEvent {
    data class Haptic(val type: XHaptic) : WearEvent

    /** Show (or refresh) the Logged confirmation for the current receipt. */
    data object ShowLogged : WearEvent

    /** Undo succeeded: show "Undone", then Main. */
    data object ShowUndone : WearEvent

    /** Breast was chosen on the Feed type screen: pick the side order, then Save. */
    data object ShowSide : WearEvent

    /** Bottle was chosen on the Feed type screen: pick the contents and the amount (both optional, inline), then Save. */
    data object ShowBottle : WearEvent

    /** Return to Main (closing pickers). */
    data object BackToMain : WearEvent

    /** Done on the Time screen: back to Logged, or Main, whichever opened it. */
    data object CloseTime : WearEvent

    /** Main or the Tile asked to move the running sleep's start: the Time screen, at the start. */
    data object ShowTime : WearEvent
}
