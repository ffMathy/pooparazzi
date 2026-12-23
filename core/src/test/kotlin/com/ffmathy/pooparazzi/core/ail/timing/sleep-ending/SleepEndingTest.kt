// ail-derived-from: SleepEnding@86610772103f357c
package com.ffmathy.pooparazzi.core.ail.timing.sleepending

import org.junit.Assert.assertEquals
import org.junit.Test

// Kotlin on the JVM allows neither ":" nor ">" in a function name, so each name
// writes "example <n> - <call> is <result>" for "example <n>: <call> => <result>".
class SleepEndingTest {

    @Test
    fun `example 1 - endsAsCancel(0, 0) is true`() {
        assertEquals(true, endsAsCancel(0L, 0L))
    }

    @Test
    fun `example 2 - endsAsCancel(0, 59999) is true`() {
        assertEquals(true, endsAsCancel(0L, 59999L))
    }

    @Test
    fun `example 3 - endsAsCancel(0, 60000) is false`() {
        assertEquals(false, endsAsCancel(0L, 60000L))
    }

    @Test
    fun `example 4 - endsAsCancel(50000, 80000) is true`() {
        assertEquals(true, endsAsCancel(50000L, 80000L))
    }

    @Test
    fun `example 5 - endsAsCancel(36000000, 36600000) is false`() {
        assertEquals(false, endsAsCancel(36000000L, 36600000L))
    }
}
