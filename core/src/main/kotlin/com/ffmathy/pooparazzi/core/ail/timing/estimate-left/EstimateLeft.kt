package com.ffmathy.pooparazzi.core.ail.timing.estimateleft

const val STEP_MILLIS: Long = 300_000L

enum class EstimateState { IN, SOON, NOW }

fun estimateState(at: Long, now: Long): EstimateState = when {
    now >= at -> EstimateState.NOW
    at - now < STEP_MILLIS -> EstimateState.SOON
    else -> EstimateState.IN
}

fun estimateLeftMillis(at: Long, now: Long): Long =
    if (estimateState(at, now) == EstimateState.IN) {
        (at - now + STEP_MILLIS - 1) / STEP_MILLIS * STEP_MILLIS
    } else {
        0L
    }

fun estimateClock(at: Long): Long = (at + STEP_MILLIS / 2) / STEP_MILLIS * STEP_MILLIS
