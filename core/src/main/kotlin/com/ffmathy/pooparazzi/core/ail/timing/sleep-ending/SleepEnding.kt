package com.ffmathy.pooparazzi.core.ail.timing.sleepending

const val MIS_TAP_MILLIS: Long = 60_000L

fun endsAsCancel(start: Long, end: Long): Boolean = end - start < MIS_TAP_MILLIS
