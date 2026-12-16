package com.ffmathy.pooparazzi.wear.tile

import android.content.ComponentName
import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.wear.protolayout.ActionBuilders.launchAction
import androidx.wear.protolayout.ActionBuilders.stringExtra
import androidx.wear.protolayout.DimensionBuilders.dp
import androidx.wear.protolayout.DimensionBuilders.expand
import androidx.wear.protolayout.DimensionBuilders.weight
import androidx.wear.protolayout.LayoutElementBuilders.FontSetting
import androidx.wear.protolayout.LayoutElementBuilders.HORIZONTAL_ALIGN_CENTER
import androidx.wear.protolayout.LayoutElementBuilders.HORIZONTAL_ALIGN_START
import androidx.wear.protolayout.LayoutElementBuilders.LayoutElement
import androidx.wear.protolayout.LayoutElementBuilders.TEXT_ALIGN_CENTER
import androidx.wear.protolayout.LayoutElementBuilders.TEXT_ALIGN_START
import androidx.wear.protolayout.LayoutElementBuilders.VERTICAL_ALIGN_BOTTOM
import androidx.wear.protolayout.LayoutElementBuilders.VERTICAL_ALIGN_CENTER
import androidx.wear.protolayout.LayoutElementBuilders.VERTICAL_ALIGN_TOP
import androidx.wear.protolayout.ModifiersBuilders.Clickable
import androidx.wear.protolayout.ModifiersBuilders.SEMANTICS_ROLE_BUTTON
import androidx.wear.protolayout.layout.androidImageResource
import androidx.wear.protolayout.layout.basicImage
import androidx.wear.protolayout.layout.box
import androidx.wear.protolayout.layout.column
import androidx.wear.protolayout.layout.imageResource
import androidx.wear.protolayout.layout.row
import androidx.wear.protolayout.layout.spacer
import androidx.wear.protolayout.material3.ButtonColors
import androidx.wear.protolayout.material3.ButtonStyle
import androidx.wear.protolayout.material3.ColorScheme
import androidx.wear.protolayout.material3.MaterialScope
import androidx.wear.protolayout.material3.Typography
import androidx.wear.protolayout.material3.button
import androidx.wear.protolayout.material3.icon
import androidx.wear.protolayout.material3.primaryLayout
import androidx.wear.protolayout.material3.text
import androidx.wear.protolayout.modifiers.LayoutModifier
import androidx.wear.protolayout.modifiers.background
import androidx.wear.protolayout.modifiers.border
import androidx.wear.protolayout.modifiers.clearSemantics
import androidx.wear.protolayout.modifiers.clickable
import androidx.wear.protolayout.modifiers.clip
import androidx.wear.protolayout.modifiers.clipBottomLeft
import androidx.wear.protolayout.modifiers.clipBottomRight
import androidx.wear.protolayout.modifiers.contentDescription
import androidx.wear.protolayout.modifiers.loadAction
import androidx.wear.protolayout.modifiers.padding
import androidx.wear.protolayout.modifiers.semanticsRole
import androidx.wear.protolayout.modifiers.tag
import androidx.wear.protolayout.types.LayoutColor
import androidx.wear.protolayout.types.LayoutString
import androidx.wear.protolayout.types.argb
import androidx.wear.protolayout.types.layoutString
import androidx.wear.protolayout.types.stringLayoutConstraint
import com.ffmathy.pooparazzi.core.domain.Expected
import com.ffmathy.pooparazzi.core.format.DOT_SEPARATOR
import com.ffmathy.pooparazzi.core.format.Labels
import com.ffmathy.pooparazzi.core.model.DiaperKind
import com.ffmathy.pooparazzi.core.model.diaperKind
import com.ffmathy.pooparazzi.core.ui.icons.XDrawables
import com.ffmathy.pooparazzi.core.ui.tokens.EventColors
import com.ffmathy.pooparazzi.core.ui.tokens.XTokens
import com.ffmathy.pooparazzi.wear.MainActivity
import com.ffmathy.pooparazzi.wear.R
import com.ffmathy.pooparazzi.wear.glance.GlanceText
import com.ffmathy.pooparazzi.wear.glance.GlanceTitle
import com.ffmathy.pooparazzi.wear.state.GuardKind
import com.ffmathy.pooparazzi.wear.surface.SurfaceText
import com.ffmathy.pooparazzi.wear.surface.TimeText
import com.ffmathy.pooparazzi.wear.ui.SMALL_WATCH_DP
import com.ffmathy.pooparazzi.wear.ui.SpokenLabels
import com.ffmathy.pooparazzi.core.R as CoreR

/**
 * The tile's fixed palette (DESIGN_SPEC §3.6, §8.5, §10.13): the watch tokens, never the system's dynamic colours,
 * so a watch-face hue cannot pass for an event colour. Fills are event containers only (night-safe).
 */
object TileTheme {
    private val watch = XTokens.Watch
    val events = XTokens.WatchEvents

    val colorScheme: ColorScheme = ColorScheme(
        primary = watch.primary.layout,
        primaryDim = watch.primaryDim.layout,
        primaryContainer = watch.primaryContainer.layout,
        onPrimary = watch.onPrimary.layout,
        onPrimaryContainer = watch.onPrimaryContainer.layout,
        secondary = watch.primary.layout,
        secondaryDim = watch.primaryDim.layout,
        secondaryContainer = watch.primaryContainer.layout,
        onSecondary = watch.onPrimary.layout,
        onSecondaryContainer = watch.onPrimaryContainer.layout,
        tertiary = watch.primary.layout,
        tertiaryDim = watch.primaryDim.layout,
        tertiaryContainer = watch.primaryContainer.layout,
        onTertiary = watch.onPrimary.layout,
        onTertiaryContainer = watch.onPrimaryContainer.layout,
        surfaceContainerLow = watch.surfaceContainerLow.layout,
        surfaceContainer = watch.surfaceContainer.layout,
        surfaceContainerHigh = watch.surfaceContainerHigh.layout,
        onSurface = watch.onSurface.layout,
        onSurfaceVariant = watch.onSurfaceVariant.layout,
        outline = watch.outline.layout,
        outlineVariant = watch.outlineVariant.layout,
        background = watch.background.layout,
        onBackground = watch.onSurface.layout,
        error = watch.error.layout,
        errorDim = watch.errorDim.layout,
        errorContainer = watch.errorContainer.layout,
        onError = watch.onError.layout,
        onErrorContainer = watch.onErrorContainer.layout,
    )

    val onSurface: LayoutColor = watch.onSurface.layout
}

/** A Compose token as a ProtoLayout colour. */
internal val Color.layout: LayoutColor get() = toArgb().argb

/**
 * The tile (DESIGN_SPEC §3.6, §10.9; V1_ADDITIONS §2.2) as a Material 3 `primaryLayout`:
 * - **title**: the guard, the just-logged confirmation ("Woke up 14:32 · Undo"), "Asleep 1h 07m", the baby's name,
 *   or the last diaper; hidden below 225 dp;
 * - **Row A**: Feed (opens the Feed type screen) with the time since the last feed;
 * - **Row B**: Diaper (opens the Diaper screen) with the time since the last diaper;
 * - **edge**: the sleep toggle.
 *
 * Feed and Diaper open the same screens as Main's buttons, so the details are asked for exactly as in the app.
 *
 * No button ever relabels or moves for feedback (§3.6): only the title changes, and the background opens Logged with
 * Undo while a confirmation shows, and otherwise, while a sleep runs, the Time screen for the sleep's start. Below 225 dp, where there is no title, the sleep toggle's first time line carries
 * the confirmation instead ("✓ Woke up 14:32"), under its unchanged word, as §3.6 allows.
 *
 * @param token makes this layout's clickable ids unique (see [TileMemory.claim]).
 * @param dynamic false renders every time-dependent text as its value at [TileUiState.now] only (screenshots;
 *   renderers too old for dynamic expressions get the static values anyway).
 */
fun MaterialScope.pooparazziTile(state: TileUiState, text: SurfaceText, token: Long, dynamic: Boolean = true): LayoutElement {
    val small = deviceConfiguration.screenWidthDp < SMALL_WATCH_DP
    val builder = TileContent(this, state, text, token, dynamic, confirmOnToggle = small)
    val undoEntry = state.undoEntryId
    val sleepStart = state.sleepStartEntryId
    val title = if (small) null else builder.title()
    return primaryLayout(
        titleSlot = title,
        mainSlot = { builder.rows() },
        bottomSlot = { builder.sleepToggle() },
        onClick = undoEntry?.let { builder.openApp(MainActivity.OPEN_LOGGED, CLICK_UNDO, it) }
            ?: sleepStart?.let { builder.openApp(MainActivity.OPEN_SLEEP_START, CLICK_SLEEP_START, it) },
    )
}

private const val CLICK_OPEN_FEED = "open_feed"
private const val CLICK_OPEN_DIAPER = "open_diaper"
private const val CLICK_UNDO = "open_undo"
private const val CLICK_SLEEP_START = "open_sleep_start"

/** Builds the pieces of [pooparazziTile] (one instance per layout). */
private class TileContent(
    private val scope: MaterialScope,
    private val state: TileUiState,
    private val text: SurfaceText,
    private val token: Long,
    private val useDynamic: Boolean,
    /** No title on this screen: the sleep toggle's first time line shows the just-logged confirmation. */
    private val confirmOnToggle: Boolean,
) {
    private val context = scope.context
    private val res = context.resources
    private val events = TileTheme.events
    private val now = state.now
    private val glanceText = GlanceText(res, text.formatters)

    /**
     * Whether the rows have room for a third line, the estimate ("Next ~15:30"). Tile text cannot step down to fit, so
     * at a large font scale the rows keep to the time since; TalkBack still reads the estimate.
     */
    private val roomForEstimates = scope.deviceConfiguration.fontScale <= MAX_ESTIMATE_FONT_SCALE

    // ---- Title ---------------------------------------------------------------------------------

    fun title(): (MaterialScope.() -> LayoutElement)? = when (val title = state.title) {
        is TileTitle.Guard -> {
            {
                val asleep = title.kind == GuardKind.ALREADY_ASLEEP
                titleRow(
                    icon = if (asleep) XDrawables.sleep else XDrawables.awake,
                    iconTint = events.sleep.strong,
                    label = res.getString(if (asleep) R.string.tile_guard_already_asleep else R.string.tile_guard_already_awake).layoutString,
                    color = events.sleep.text,
                    spoken = null,
                )
            }
        }
        is TileTitle.Logged -> { { loggedTitle(title.feedback) } }
        is TileTitle.Glance -> glanceTitle(title.title)
    }

    private fun glanceTitle(title: GlanceTitle): (MaterialScope.() -> LayoutElement)? = when (title) {
        is GlanceTitle.Asleep -> {
            {
                val asleep = text.template(SurfaceText.Template.of(res, R.string.tile_title_asleep), text.duration(title.sleep.startMillis, now))
                val spoken = text.template(SurfaceText.Template.of(res, R.string.tile_cd_asleep), text.spokenDuration(title.sleep.startMillis, now))
                titleRow(
                    icon = XDrawables.sleepRunning,
                    iconTint = events.sleep.strong,
                    // Start-aligned in its constraint box, so the text stays next to its icon while it grows.
                    label = asleep.layout(TEXT_ALIGN_START),
                    color = events.sleep.text,
                    spoken = spoken,
                )
            }
        }
        is GlanceTitle.Name -> { { scope.text(title.name.layoutString, typography = Typography.TITLE_SMALL, color = TileTheme.onSurface) } }
        is GlanceTitle.LastDiaper -> {
            {
                val diaper = title.diaper
                val kind = diaper.diaperKind ?: DiaperKind.PLAIN
                val word = res.getString(Labels.diaperKindStatus(kind))
                val line = text.template(SurfaceText.Template(res.getString(R.string.tile_title_last_diaper, word, SurfaceText.Template.PLACEHOLDER)), text.ago(diaper.startMillis, now))
                // Read as "pee and poop", never the status word "Both" or a "+".
                val spokenWord = res.getString(SpokenLabels.diaperKind(kind)).lowercase(text.formatters.clock.locale)
                val spoken = text.template(
                    SurfaceText.Template(res.getString(R.string.tile_cd_last_diaper, spokenWord, SurfaceText.Template.PLACEHOLDER)),
                    text.spokenAgo(diaper.startMillis, now),
                )
                scope.text(
                    line.layout(TEXT_ALIGN_CENTER),
                    modifier = LayoutModifier.contentDescription(spoken.static, spoken.dynamic.takeIf { useDynamic }),
                    typography = Typography.TITLE_SMALL,
                    color = TileTheme.onSurface,
                )
            }
        }
        GlanceTitle.None -> null
    }

    /**
     * What a just-logged confirmation says: its glyph, word, time (none for "Sleep cancelled") and spoken form, and
     * [shortLabel], a shorter word for the sleep toggle's line ("Cancelled" under "Start sleep").
     */
    private class Confirmation(
        @DrawableRes val glyph: Int,
        val glyphTint: Color,
        val label: String,
        val time: String?,
        val spoken: String,
        val shortLabel: String? = null,
    )

    private fun confirmation(feedback: TileFeedback): Confirmation {
        val undoHint = { said: String -> res.getString(R.string.tile_cd_logged, said) }
        val atTime = { said: String, time: String -> res.getString(CoreR.string.receipt_at_time, said, time) }
        return when (feedback.kind) {
            TileFeedbackKind.SLEEP_STARTED -> {
                val time = text.clock(feedback.atMillis)
                val label = res.getString(R.string.logged_fell_asleep)
                Confirmation(XDrawables.check, events.sleep.strong, label, time, undoHint(atTime(label, time)))
            }
            TileFeedbackKind.WOKE_UP -> {
                val time = text.clock(feedback.atMillis)
                val label = res.getString(CoreR.string.action_woke_up)
                Confirmation(XDrawables.check, events.sleep.strong, label, time, undoHint(atTime(label, time)))
            }
            TileFeedbackKind.SLEEP_CANCELLED -> {
                val label = res.getString(CoreR.string.receipt_sleep_cancelled)
                Confirmation(XDrawables.wake, events.sleep.strong, label, null, undoHint(label), res.getString(R.string.tile_toggle_sleep_cancelled))
            }
        }
    }

    /**
     * "✓ Woke up 14:32 · ↶ Undo" (DESIGN_SPEC §3.6 just-logged title), "Sleep cancelled · Undo" (§4.4: with Undo). The
     * background tap is the undo path.
     */
    private fun MaterialScope.loggedTitle(feedback: TileFeedback): LayoutElement {
        val confirmation = confirmation(feedback)
        val label = confirmation.label
        val time = confirmation.time
        val undo = res.getString(CoreR.string.action_undo)
        // Drops the glyphs (then the time) where the language's words would not fit the title slot.
        val parts = LoggedTitleParts.fitting(
            label = label,
            time = time,
            separator = DOT_SEPARATOR,
            undo = undo,
            maxWidthDp = TileTextMeasure.titleSlotWidthDp(deviceConfiguration),
            measure = TileTextMeasure(deviceConfiguration.fontScale),
        )
        val lead = if (parts.time && time != null) res.getString(R.string.tile_title_logged, label, time) else label
        val pieces = buildList {
            if (parts.check) {
                add(glyph(confirmation.glyph, confirmation.glyphTint, TITLE_ICON))
                add(spacer(width = dp(LoggedTitleParts.CHECK_GAP_DP)))
            }
            add(plainText((lead + DOT_SEPARATOR).layoutString, Typography.TITLE_SMALL, TileTheme.onSurface))
            if (parts.undoGlyph) {
                add(glyph(XDrawables.undo, XTokens.Watch.onSurface, TITLE_ICON))
                add(spacer(width = dp(LoggedTitleParts.UNDO_GAP_DP)))
            }
            add(plainText(undo.layoutString, Typography.TITLE_SMALL, TileTheme.onSurface, bold = true))
        }
        return row(
            *pieces.toTypedArray(),
            modifier = LayoutModifier.contentDescription(confirmation.spoken),
            verticalAlignment = VERTICAL_ALIGN_CENTER,
        )
    }

    /** Icon 14 + 4 + one line of titleSmall, read as one sentence. */
    private fun MaterialScope.titleRow(@DrawableRes icon: Int, iconTint: Color, label: LayoutString, color: Color, spoken: TimeText?): LayoutElement =
        row(
            glyph(icon, iconTint, TITLE_ICON),
            spacer(width = dp(4f)),
            plainText(label, Typography.TITLE_SMALL, color.layout),
            modifier = when {
                spoken != null -> LayoutModifier.contentDescription(spoken.static, spoken.dynamic.takeIf { useDynamic })
                else -> LayoutModifier.contentDescription(label.staticValue, label.dynamicValue)
            },
            verticalAlignment = VERTICAL_ALIGN_CENTER,
        )

    // ---- Main slot ---------------------------------------------------------------------------

    fun rows(): LayoutElement = column(
        rowA(),
        spacer(height = dp(ROW_GAP)),
        rowB(),
        width = expand(),
        height = expand(),
        horizontalAlignment = HORIZONTAL_ALIGN_CENTER,
    )

    /** Row A: Feed opens the app's Feed type screen; feeds are never logged from the tile. */
    private fun rowA(): LayoutElement = with(scope) {
        val lastFeed = state.lastFeed
        val next = state.glance.nextFeed
        val spoken = lastFeed?.let {
            text.template(SurfaceText.Template.of(res, R.string.tile_cd_feed), text.spokenAgo(it.startMillis, now))
        }?.withNext(next?.let(glanceText::nextFeedSpoken))
        val description = LayoutModifier.contentDescription(
            spoken?.static ?: res.getString(R.string.tile_cd_feed_none),
            spoken?.dynamic?.takeIf { useDynamic },
        )
        val secondary = lastFeed?.let { text.since(it.startMillis, now).layout(TEXT_ALIGN_START) }
            ?: res.getString(R.string.status_no_feed_yet).layoutString
        sheetButton(
            events.feed, XDrawables.feed, secondary,
            secondaryIcon = XDrawables.history.takeIf { lastFeed != null },
            next = next?.takeIf { lastFeed != null && roomForEstimates }?.let { estimate(it, TEXT_ALIGN_START) },
            description = description,
            onClick = openApp(MainActivity.OPEN_FEED_TYPE, CLICK_OPEN_FEED),
        )
    }

    /** Row B: Diaper opens the app's Diaper screen (pee, poop, colour, texture); diapers are never logged from the tile. */
    private fun rowB(): LayoutElement = with(scope) {
        val lastDiaper = state.lastDiaper
        val next = state.glance.nextPoop
        val spoken = lastDiaper?.let {
            text.template(SurfaceText.Template.of(res, R.string.tile_cd_diaper), text.spokenAgo(it.startMillis, now))
        }?.withNext(next?.let(glanceText::nextPoopSpoken))
        val description = LayoutModifier.contentDescription(
            spoken?.static ?: res.getString(R.string.tile_cd_diaper_none),
            spoken?.dynamic?.takeIf { useDynamic },
        )
        val secondary = lastDiaper?.let { text.since(it.startMillis, now).layout(TEXT_ALIGN_START) }
            ?: res.getString(R.string.status_no_diaper_yet).layoutString
        sheetButton(
            events.diaper, XDrawables.diaper, secondary,
            secondaryIcon = XDrawables.history.takeIf { lastDiaper != null },
            next = next?.takeIf { lastDiaper != null && roomForEstimates }?.let { estimate(it, TEXT_ALIGN_START) },
            description = description,
            onClick = openApp(MainActivity.OPEN_DIAPER, CLICK_OPEN_DIAPER),
        )
    }

    /**
     * An estimate's line after the `upcoming` icon, kept current by the renderer ("55m" → "soon" → "4m ago"), as on
     * Main.
     */
    private fun estimate(expected: Expected, alignment: Int): LayoutString {
        val (ahead, soon, due) = glanceText.shortTemplate()
        return text.estimate(expected.atMillis, glanceText.nextShort(expected, now), ahead, soon, due).layout(alignment)
    }

    /** [this] read on with the estimate after it ("…, next feed expected around 15:30"). */
    private fun TimeText.withNext(nextSpoken: String?): TimeText =
        if (nextSpoken == null) this else text.template(SurfaceText.Template(res.getString(R.string.spoken_pair, SurfaceText.Template.PLACEHOLDER, nextSpoken)), this)

    /**
     * A full-width row that opens one of the app's logging screens, as Main's rows: the event's icon (no label: the
     * icon says it, and [description] names it), then the time since the last one after [secondaryIcon] (`history`,
     * "⟲ 2h 10m") over the estimate of the next one after `upcoming` ([next], "⟳ 55m"), at the size a label had.
     */
    private fun MaterialScope.sheetButton(
        event: EventColors,
        @DrawableRes icon: Int,
        secondary: LayoutString,
        @DrawableRes secondaryIcon: Int?,
        next: LayoutString?,
        description: LayoutModifier,
        onClick: Clickable,
    ): LayoutElement = button(
        onClick = onClick,
        modifier = description,
        iconContent = { glyph(icon, event.strong, ROW_ICON) },
        labelContent = {
            val since = iconLine(secondaryIcon, secondary, Typography.LABEL_MEDIUM, event.onContainer, LINE_ICON, TEXT_ALIGN_START)
            if (next == null) {
                since
            } else {
                column(since, iconLine(XDrawables.upcoming, next, Typography.LABEL_MEDIUM, event.onContainer, LINE_ICON, TEXT_ALIGN_START), horizontalAlignment = HORIZONTAL_ALIGN_START)
            }
        },
        width = expand(),
        height = weight(1f),
        colors = ButtonColors(
            containerColor = event.container.layout,
            iconColor = event.strong.layout,
            labelColor = event.onContainer.layout,
            secondaryLabelColor = event.onContainer.layout,
        ),
        style = ButtonStyle.smallButtonStyle(),
        contentPadding = padding(start = ROW_START_PADDING, top = 4f, end = ROW_END_PADDING, bottom = 4f),
    )

    // ---- Edge ------------------------------------------------------------------------------------

    /**
     * The sleep toggle: "Start sleep" (SLEEP container) or "Woke up" (containerLit + 1.5 dp strong border), over how
     * long the baby has been awake or asleep after `history` ("⟲ 1h 05m") and the expected next sleep or wake-up after
     * `upcoming` ("⟳ 50m"), as the phone's widget toggle. Below 225 dp, where there is no title, a just-logged
     * confirmation takes the first time line for its 10 s ("✓ Woke up 14:32"); the word and the tap stay the toggle's.
     */
    fun sleepToggle(): LayoutElement = with(scope) {
        val sleep = events.sleep
        val asleep = state.runningSleep != null
        val label = res.getString(if (asleep) CoreR.string.action_woke_up else CoreR.string.action_start_sleep)
        val since = state.glance.sleepStateSince
        val next = state.glance.nextSleep
        val action = res.getString(if (asleep) R.string.cd_woke_up_end_sleep else CoreR.string.action_start_sleep)
        // Read as "Start sleep, Awake since 13:27, expected to sleep again around 15:20".
        val spokenSince = since?.let {
            res.getString(R.string.status_since, res.getString(if (asleep) CoreR.string.status_asleep else CoreR.string.status_awake), text.formatters.relative.since(it, text.zone))
        }
        val toggleDescription = listOfNotNull(action, spokenSince, next?.let { glanceText.nextSleepSpoken(it, asleep) })
            .reduce { said, more -> res.getString(R.string.spoken_pair, said, more) }
        val confirmed = (state.title as? TileTitle.Logged)?.feedback?.takeIf { confirmOnToggle }?.let(::confirmation)
        // The confirmation first: on these watches nothing else says it.
        val description = confirmed?.let { res.getString(R.string.spoken_then_action, it.spoken, toggleDescription) } ?: toggleDescription
        val modifier = LayoutModifier.contentDescription(description)
        // The tap says what it showed: "Woke up" for this sleep, or "Start sleep" (see TileActions).
        val clickId = state.runningSleep?.let { TileAction.SLEEP_END.clickId(token, it.id) } ?: TileAction.SLEEP_START.clickId(token)
        // Fixed-size type, as the stock EdgeButton's: a larger font would cut "Start sleep" at the button's width.
        val word = plainText(label.layoutString, Typography.LABEL_MEDIUM, sleep.onContainer.layout, scalable = false)
        // Start-aligned, so each time sits right after its icon; each line is centred under the word.
        val sinceLine = when {
            confirmed != null -> confirmationLine(confirmed)
            since != null -> iconLine(XDrawables.history, text.since(since, now).layout(TEXT_ALIGN_START), Typography.LABEL_SMALL, sleep.onContainer, LINE_ICON, TEXT_ALIGN_START, scalable = false)
            else -> null
        }
        val lines = listOfNotNull(
            sinceLine,
            next?.let { iconLine(XDrawables.upcoming, estimate(it, TEXT_ALIGN_START), Typography.LABEL_SMALL, sleep.onContainer, LINE_ICON, TEXT_ALIGN_START, scalable = false) },
        )
        val content = if (lines.isEmpty()) word else column(word, *lines.toTypedArray(), horizontalAlignment = HORIZONTAL_ALIGN_CENTER)
        tallEdgeButton(
            onClick = Clickable.Builder().setId(clickId).setOnClick(loadAction()).build(),
            modifier = if (asleep) modifier.border(LIT_BORDER, sleep.strong.layout) else modifier,
            container = (if (asleep) sleep.containerLit else sleep.container).layout,
            content = content,
        )
    }

    /**
     * A just-logged confirmation as the sleep toggle's first time line: the longest of "✓ Woke up 14:32",
     * "Woke up 14:32" and "Woke up" that fits the button's width (§3.6); "Cancelled" for a "Sleep cancelled" too long
     * for it.
     */
    private fun MaterialScope.confirmationLine(confirmed: Confirmation): LayoutElement {
        val fit = ToggleConfirmation.fitting(
            label = confirmed.label,
            labelWithTime = confirmed.time?.let { res.getString(R.string.tile_title_logged, confirmed.label, it) },
            shortLabel = confirmed.shortLabel,
            maxWidthDp = edgeContentWidthDp(deviceConfiguration.screenWidthDp.toFloat()),
            // The toggle's lines keep their size at any font scale.
            measure = TileTextMeasure.labelSmall(1f),
        )
        val line = fit.text.layoutString
        val color = events.sleep.onContainer
        return if (fit.glyph) {
            row(
                glyph(confirmed.glyph, confirmed.glyphTint, LINE_ICON),
                spacer(width = dp(ToggleConfirmation.GLYPH_GAP_DP)),
                plainText(line, Typography.LABEL_SMALL, color.layout, TEXT_ALIGN_START, scalable = false),
                verticalAlignment = VERTICAL_ALIGN_CENTER,
            )
        } else {
            plainText(line, Typography.LABEL_SMALL, color.layout, TEXT_ALIGN_CENTER, scalable = false)
        }
    }

    /**
     * The stock EdgeButton (`textEdgeButton`) with room for two lines: its shape, width, top padding and "EB" tag (so
     * `primaryLayout` hugs it to the screen's bottom edge), but [EDGE_HEIGHT] tall instead of 46 dp, so the expected next
     * sleep fits under the word at a readable size. The rows above are shorter for it.
     */
    private fun MaterialScope.tallEdgeButton(onClick: Clickable, modifier: LayoutModifier, container: LayoutColor, content: LayoutElement): LayoutElement {
        val screen = deviceConfiguration.screenWidthDp.toFloat()
        val width = edgeWidthDp(screen)
        val height = if (screen >= SMALL_WATCH_DP) EDGE_HEIGHT else EDGE_HEIGHT_SMALL
        val button = box(
            content,
            modifier = modifier
                .semanticsRole(SEMANTICS_ROLE_BUTTON)
                .clickable(onClick)
                .background(container)
                .clip(EDGE_TOP_CORNER)
                .clipBottomLeft(width / 2, height - EDGE_TOP_CORNER)
                .clipBottomRight(width / 2, height - EDGE_TOP_CORNER)
                .padding(start = EDGE_SIDE_PADDING, top = EDGE_TOP_PADDING, end = EDGE_SIDE_PADDING, bottom = 0f),
            width = dp(width),
            height = dp(height),
            horizontalAlignment = HORIZONTAL_ALIGN_CENTER,
            verticalAlignment = VERTICAL_ALIGN_TOP,
        )
        return box(
            button,
            modifier = LayoutModifier.tag(EDGE_BUTTON_TAG).padding(start = 0f, top = 0f, end = 0f, bottom = EDGE_BOTTOM_MARGIN),
            width = dp(screen),
            height = dp(height + EDGE_BOTTOM_MARGIN),
            horizontalAlignment = HORIZONTAL_ALIGN_CENTER,
            verticalAlignment = VERTICAL_ALIGN_BOTTOM,
        )
    }

    /** The stock EdgeButton's width on a [screen] dp wide watch (EdgeButtonDefaults' side margins). */
    private fun edgeWidthDp(screen: Float): Float {
        val marginPercent = if (screen >= SMALL_WATCH_DP) 26f else 24f
        return screen * (100f - 2 * marginPercent) / 100f
    }

    /** The width the sleep toggle's lines have inside its side padding. */
    private fun edgeContentWidthDp(screen: Float): Float = edgeWidthDp(screen) - 2 * EDGE_SIDE_PADDING

    // ---- Helpers ---------------------------------------------------------------------------------

    /** A launch of the app at [open] (Feed type, Side, or Logged for [entryId] with Undo active at once). */
    fun openApp(open: String, id: String, entryId: String? = null): Clickable {
        val extras = buildMap {
            put(MainActivity.EXTRA_OPEN, stringExtra(open))
            entryId?.let { put(MainActivity.EXTRA_ENTRY_ID, stringExtra(it)) }
        }
        return Clickable.Builder()
            .setId(id)
            .setOnClick(launchAction(ComponentName(context, MainActivity::class.java), extras))
            .build()
    }

    private fun MaterialScope.glyph(@DrawableRes res: Int, tint: Color, size: Float): LayoutElement =
        icon(imageResource(androidImageResource(res)), width = dp(size), height = dp(size), tintColor = tint.layout)

    /** [value] after [icon] (`history`, `upcoming`) at about the text's size, or the text alone with no icon. */
    private fun MaterialScope.iconLine(
        @DrawableRes icon: Int?,
        value: LayoutString,
        typography: Int,
        color: Color,
        iconSize: Float,
        alignment: Int = TEXT_ALIGN_CENTER,
        scalable: Boolean = true,
    ): LayoutElement {
        val line = plainText(value, typography, color.layout, alignment, scalable = scalable)
        return if (icon == null) line else row(glyph(icon, color, iconSize), spacer(width = dp(3f)), line, verticalAlignment = VERTICAL_ALIGN_CENTER)
    }

    private fun MaterialScope.plainText(
        value: LayoutString,
        typography: Int,
        color: LayoutColor,
        alignment: Int = TEXT_ALIGN_CENTER,
        bold: Boolean = false,
        /** False keeps [typography] at its size whatever the font scale (as the stock EdgeButton's label). */
        scalable: Boolean = true,
    ): LayoutElement = text(
        value,
        typography = typography,
        color = color,
        alignment = alignment,
        scalable = scalable,
        settings = if (bold) listOf(FontSetting.weight(BOLD)) else emptyList(),
        modifier = LayoutModifier.clearSemantics(),
    )

    /**
     * A [TimeText] as tile text: dynamic with its static fallback, sized for the widest value it can tick to
     * ("9m ago" → "23h 59m ago"), or the static value only.
     */
    private fun TimeText.layout(alignment: Int): LayoutString =
        if (useDynamic) {
            LayoutString(static, dynamic, stringLayoutConstraint(longest, alignment))
        } else {
            static.layoutString
        }

    companion object {
        const val TITLE_ICON = TileTextMeasure.TITLE_ICON_DP
        const val ROW_ICON = 24f

        /** The `history` / `upcoming` icon before a row's labelMedium line, and before the EdgeButton's smallest line. */
        const val LINE_ICON = 14f

        /** The sleep toggle's height (the stock EdgeButton's is 46 dp), and below 225 dp. */
        const val EDGE_HEIGHT = 70f
        const val EDGE_HEIGHT_SMALL = 62f

        /** The stock EdgeButton's shape and padding (EdgeButtonDefaults). */
        const val EDGE_TOP_CORNER = 17f
        const val EDGE_TOP_PADDING = 10f
        const val EDGE_SIDE_PADDING = 8f
        const val EDGE_BOTTOM_MARGIN = 3f

        /** The tag `primaryLayout` knows the stock EdgeButton by (EdgeButtonDefaults.METADATA_TAG, internal). */
        const val EDGE_BUTTON_TAG = "EB"

        /** The largest font scale at which a row's estimate still fits as its third line. */
        const val MAX_ESTIMATE_FONT_SCALE = 1.15f
        const val ROW_GAP = 6f
        const val ROW_START_PADDING = 16f
        const val ROW_END_PADDING = 14f
        const val LIT_BORDER = 1.5f
        const val BOLD = 700
    }
}
