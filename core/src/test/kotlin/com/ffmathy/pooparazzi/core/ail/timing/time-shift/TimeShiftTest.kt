// ail-derived-from: TimeShift@5fd714dee2887489
package com.ffmathy.pooparazzi.core.ail.timing.timeshift

import org.junit.Assert.assertEquals
import org.junit.Test

// The JVM does not allow : [ ] < > in a method name, so each test is named after its example
// without them, and the example stands verbatim above it.
class TimeShiftTest {

    // example 1: shiftLimits("feed", 36000000, 36030000, nothing, []) => { minOffset: -720, maxOffset: 0 }
    @Test
    fun `example 1 - shiftLimits(feed, 36000000, 36030000, nothing, no others) = { minOffset -720, maxOffset 0 }`() {
        assertEquals(
            ShiftLimits(minOffset = -720, maxOffset = 0),
            shiftLimits(ShiftKind.FEED, 36000000L, 36030000L, null, emptyList()),
        )
    }

    // example 2: shiftLimits("diaper", 36000000, 36600000, nothing, []) => { minOffset: -720, maxOffset: 10 }
    @Test
    fun `example 2 - shiftLimits(diaper, 36000000, 36600000, nothing, no others) = { minOffset -720, maxOffset 10 }`() {
        assertEquals(
            ShiftLimits(minOffset = -720, maxOffset = 10),
            shiftLimits(ShiftKind.DIAPER, 36000000L, 36600000L, null, emptyList()),
        )
    }

    // example 3: shiftLimits("wakeUp", 21185000, 21185000, { start: 20570000, end: 21185000 }, []) => { minOffset: -9, maxOffset: 0 }
    @Test
    fun `example 3 - shiftLimits(wakeUp, 21185000, 21185000, { start 20570000, end 21185000 }, no others) = { minOffset -9, maxOffset 0 }`() {
        assertEquals(
            ShiftLimits(minOffset = -9, maxOffset = 0),
            shiftLimits(
                ShiftKind.WAKE_UP,
                21185000L,
                21185000L,
                SleepSpan(start = 20570000L, end = 21185000L),
                emptyList(),
            ),
        )
    }

    // example 4: shiftLimits("wakeUp", 21185000, 22000000, { start: 20570000, end: 21185000 }, [{ start: 21600000, end: nothing }]) => { minOffset: -9, maxOffset: 6 }
    @Test
    fun `example 4 - shiftLimits(wakeUp, 21185000, 22000000, { start 20570000, end 21185000 }, { start 21600000, end nothing }) = { minOffset -9, maxOffset 6 }`() {
        assertEquals(
            ShiftLimits(minOffset = -9, maxOffset = 6),
            shiftLimits(
                ShiftKind.WAKE_UP,
                21185000L,
                22000000L,
                SleepSpan(start = 20570000L, end = 21185000L),
                listOf(SleepSpan(start = 21600000L, end = null)),
            ),
        )
    }

    // example 5: shiftLimits("sleepStart", 36000000, 37800000, { start: 36000000, end: nothing }, [{ start: 30000000, end: 35100000 }]) => { minOffset: -15, maxOffset: 30 }
    @Test
    fun `example 5 - shiftLimits(sleepStart, 36000000, 37800000, { start 36000000, end nothing }, { start 30000000, end 35100000 }) = { minOffset -15, maxOffset 30 }`() {
        assertEquals(
            ShiftLimits(minOffset = -15, maxOffset = 30),
            shiftLimits(
                ShiftKind.SLEEP_START,
                36000000L,
                37800000L,
                SleepSpan(start = 36000000L, end = null),
                listOf(SleepSpan(start = 30000000L, end = 35100000L)),
            ),
        )
    }

    // example 6: shiftLimits("sleepStart", 36000000, 37800000, { start: 36000000, end: 36600000 }, []) => { minOffset: -720, maxOffset: 9 }
    @Test
    fun `example 6 - shiftLimits(sleepStart, 36000000, 37800000, { start 36000000, end 36600000 }, no others) = { minOffset -720, maxOffset 9 }`() {
        assertEquals(
            ShiftLimits(minOffset = -720, maxOffset = 9),
            shiftLimits(
                ShiftKind.SLEEP_START,
                36000000L,
                37800000L,
                SleepSpan(start = 36000000L, end = 36600000L),
                emptyList(),
            ),
        )
    }

    // example 7: shiftLimits("wakeUp", 100000000, 100000000, { start: 10000000, end: 100000000 }, []) => { minOffset: -720, maxOffset: 0 }
    @Test
    fun `example 7 - shiftLimits(wakeUp, 100000000, 100000000, { start 10000000, end 100000000 }, no others) = { minOffset -720, maxOffset 0 }`() {
        assertEquals(
            ShiftLimits(minOffset = -720, maxOffset = 0),
            shiftLimits(
                ShiftKind.WAKE_UP,
                100000000L,
                100000000L,
                SleepSpan(start = 10000000L, end = 100000000L),
                emptyList(),
            ),
        )
    }
}
