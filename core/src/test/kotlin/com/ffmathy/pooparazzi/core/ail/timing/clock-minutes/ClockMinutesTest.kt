// ail-derived-from: ClockMinutes@2774eb198c4d8f3c
package com.ffmathy.pooparazzi.core.ail.timing.clockminutes

import org.junit.Assert.assertEquals
import org.junit.Test

// Kotlin on the JVM does not allow ":" or ">" in a function name, so
// "example <n>: <call> => <result>" is written "example <n> - <call> = <result>".
class ClockMinutesTest {
    @Test
    fun `example 1 - clockMinutesBetween(49470000, 52330000) = 48`() {
        assertEquals(48, clockMinutesBetween(49_470_000L, 52_330_000L))
    }

    @Test
    fun `example 2 - clockMinutesBetween(59000, 61000) = 1`() {
        assertEquals(1, clockMinutesBetween(59_000L, 61_000L))
    }

    @Test
    fun `example 3 - clockMinutesBetween(60000, 119999) = 0`() {
        assertEquals(0, clockMinutesBetween(60_000L, 119_999L))
    }

    @Test
    fun `example 4 - clockMinutesBetween(61000, 59000) = 0`() {
        assertEquals(0, clockMinutesBetween(61_000L, 59_000L))
    }

    @Test
    fun `example 5 - clockMinutesBetween(-1, 0) = 1`() {
        assertEquals(1, clockMinutesBetween(-1L, 0L))
    }
}
