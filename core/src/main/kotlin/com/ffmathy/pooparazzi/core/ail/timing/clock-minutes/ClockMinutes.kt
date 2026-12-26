package com.ffmathy.pooparazzi.core.ail.timing.clockminutes

fun clockMinutesBetween(from: Long, to: Long): Int =
    (Math.floorDiv(to, 60_000L) - Math.floorDiv(from, 60_000L)).coerceAtLeast(0L).toInt()
