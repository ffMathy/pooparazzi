package com.ffmathy.pooparazzi.wear.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.dp
import com.ffmathy.pooparazzi.core.ui.time.rememberReducedMotion
import kotlin.math.cos
import kotlin.math.sin

/** Half the hint's sweep, either side of 3 o'clock. */
private const val HALF_SWEEP = 11f

/** Half the thumb's sweep. */
private const val THUMB_HALF = 4f

/** How far the thumb travels from the middle while it shows the turn. */
private const val SWING = HALF_SWEEP - THUMB_HALF - 1.5f

/** One leg of the swing (middle → top, top → bottom, bottom → middle). */
private const val SWING_LEG_MILLIS = 380

/** The pause before the swing, so it reads after the screen's own entrance. */
private const val SWING_DELAY_MILLIS = 350L

/**
 * The crown hint (DESIGN_SPEC §3.5.4, §3.5.6): a short track along the bezel at 3 o'clock, beside the crown, with an
 * arrowhead at each end and a thumb in [accent]. When it appears the thumb swings up and down twice, as if the crown
 * turned, and settles in the middle; with reduced motion, in ambient and in previews it stands still (ambient: the
 * track and arrows in [track], no thumb). Decorative: the crown's action is in the screen's own labels.
 *
 * Wear OS shows no such hint by itself: its scroll indicator appears only for scrolling content, which the Logged and
 * Time screens are not. The display turns with the watch's crown setting, so 3 o'clock is always beside the crown.
 */
@Composable
fun CrownHint(accent: Color, track: Color, ambient: Boolean, key: Any? = Unit, modifier: Modifier = Modifier) {
    val reducedMotion = rememberReducedMotion()
    val inspection = LocalInspectionMode.current
    val swing = remember(key) { Animatable(0f) }
    LaunchedEffect(key, reducedMotion, ambient) {
        if (inspection || reducedMotion || ambient) {
            swing.snapTo(0f)
            return@LaunchedEffect
        }
        kotlinx.coroutines.delay(SWING_DELAY_MILLIS)
        repeat(2) {
            swing.animateTo(-1f, tween(SWING_LEG_MILLIS, easing = FastOutSlowInEasing))
            swing.animateTo(1f, tween(SWING_LEG_MILLIS * 2, easing = FastOutSlowInEasing))
            swing.animateTo(0f, tween(SWING_LEG_MILLIS, easing = FastOutSlowInEasing))
        }
    }
    Canvas(modifier.fillMaxSize().clearAndSetSemantics { }) {
        // Inside the Logged drain arc (r = screen − 3) with room for its stroke.
        val radius = size.minDimension / 2f - 11.dp.toPx()
        val topLeft = Offset(center.x - radius, center.y - radius)
        val arcSize = Size(radius * 2, radius * 2)
        val trackColor = if (ambient) track else track.copy(alpha = 0.55f)
        drawArc(
            color = trackColor,
            startAngle = -HALF_SWEEP,
            sweepAngle = HALF_SWEEP * 2,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
        )
        arrowhead(radius, -HALF_SWEEP - 2.5f, up = true, color = trackColor)
        arrowhead(radius, HALF_SWEEP + 2.5f, up = false, color = trackColor)
        if (!ambient) {
            val middle = swing.value * SWING
            drawArc(
                color = accent,
                startAngle = middle - THUMB_HALF,
                sweepAngle = THUMB_HALF * 2,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round),
            )
        }
    }
}

/** A small chevron on the circle of [radius] at [degrees] (clockwise from 3 o'clock), pointing along it. */
private fun DrawScope.arrowhead(radius: Float, degrees: Float, up: Boolean, color: Color) {
    val angle = Math.toRadians(degrees.toDouble())
    val tip = Offset(center.x + radius * cos(angle).toFloat(), center.y + radius * sin(angle).toFloat())
    // Along the circle, towards the end the arrow points at; and across it.
    val sign = if (up) -1f else 1f
    val along = Offset(-sin(angle).toFloat() * sign, cos(angle).toFloat() * sign)
    val across = Offset(cos(angle).toFloat(), sin(angle).toFloat())
    val back = 4.dp.toPx()
    val wide = 3.5.dp.toPx()
    val path = Path().apply {
        moveTo(tip.x - along.x * back + across.x * wide, tip.y - along.y * back + across.y * wide)
        lineTo(tip.x, tip.y)
        lineTo(tip.x - along.x * back - across.x * wide, tip.y - along.y * back - across.y * wide)
    }
    drawPath(path, color, style = Stroke(width = 1.5.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
}
