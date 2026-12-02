package com.ffmathy.pooparazzi.phone

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher

/**
 * The chart's summary: [summary] (the dates, the highest and lowest, what is left out), then one sentence per stacked
 * part, "Poop only 1.3 a day." (StatisticsChart's spoken summary; the parts' values are checked on their own).
 */
fun hasChartSummary(summary: String): SemanticsMatcher = SemanticsMatcher("chart summary \"$summary\" then its parts") { node ->
    val spoken = node.config.getOrElseNullable(SemanticsProperties.ContentDescription) { null }?.joinToString() ?: return@SemanticsMatcher false
    spoken.startsWith("$summary ") && spoken.removePrefix("$summary ").split(". ").all { it.isNotBlank() } && spoken.endsWith(".")
}

