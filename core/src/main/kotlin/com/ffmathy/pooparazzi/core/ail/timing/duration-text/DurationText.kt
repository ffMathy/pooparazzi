package com.ffmathy.pooparazzi.core.ail.timing.durationtext

enum class DurationUnit { DAY, HOUR, MINUTE }

data class DurationPart(val number: String, val unit: DurationUnit)

data class SpokenPart(val count: Int, val unit: DurationUnit)

private const val MINUTES_PER_HOUR = 60
private const val HOURS_PER_DAY = 24
private const val MINUTES_PER_DAY = HOURS_PER_DAY * MINUTES_PER_HOUR

fun durationParts(minutes: Int): List<DurationPart> = when {
    minutes < 1 -> listOf(DurationPart("<1", DurationUnit.MINUTE))
    minutes < MINUTES_PER_HOUR -> listOf(DurationPart(minutes.toString(), DurationUnit.MINUTE))
    minutes < MINUTES_PER_DAY -> listOf(
        DurationPart((minutes / MINUTES_PER_HOUR).toString(), DurationUnit.HOUR),
        DurationPart((minutes % MINUTES_PER_HOUR).toString().padStart(2, '0'), DurationUnit.MINUTE),
    )
    else -> listOf(
        DurationPart((minutes / MINUTES_PER_DAY).toString(), DurationUnit.DAY),
        DurationPart((minutes % MINUTES_PER_DAY / MINUTES_PER_HOUR).toString(), DurationUnit.HOUR),
    )
}

fun spokenParts(minutes: Int): List<SpokenPart> = when {
    minutes < 1 -> emptyList()
    minutes < MINUTES_PER_HOUR -> listOf(SpokenPart(minutes, DurationUnit.MINUTE))
    minutes < MINUTES_PER_DAY -> listOf(
        SpokenPart(minutes / MINUTES_PER_HOUR, DurationUnit.HOUR),
        SpokenPart(minutes % MINUTES_PER_HOUR, DurationUnit.MINUTE),
    ).filter { it.count > 0 }
    else -> listOf(
        SpokenPart(minutes / MINUTES_PER_DAY, DurationUnit.DAY),
        SpokenPart(minutes % MINUTES_PER_DAY / MINUTES_PER_HOUR, DurationUnit.HOUR),
    ).filter { it.count > 0 }
}
