// ail-derived-from: DurationText@4d9b093b6e2febd6
package com.ffmathy.pooparazzi.core.ail.timing.durationtext

import org.junit.Assert.assertEquals
import org.junit.Test

// The JVM does not allow ":", "[", "]", "<" or ">" in a method name, so each test is named after
// its example's number and call, and the full example stands above it.
class DurationTextTest {

    // example 1: durationParts(0) => [{ number: "<1", unit: "minute" }]
    @Test
    fun `example 1, durationParts(0)`() {
        assertEquals(
            listOf(DurationPart(number = "<1", unit = DurationUnit.MINUTE)),
            durationParts(0),
        )
    }

    // example 2: durationParts(-5) => [{ number: "<1", unit: "minute" }]
    @Test
    fun `example 2, durationParts(-5)`() {
        assertEquals(
            listOf(DurationPart(number = "<1", unit = DurationUnit.MINUTE)),
            durationParts(-5),
        )
    }

    // example 3: durationParts(1) => [{ number: "1", unit: "minute" }]
    @Test
    fun `example 3, durationParts(1)`() {
        assertEquals(
            listOf(DurationPart(number = "1", unit = DurationUnit.MINUTE)),
            durationParts(1),
        )
    }

    // example 4: durationParts(48) => [{ number: "48", unit: "minute" }]
    @Test
    fun `example 4, durationParts(48)`() {
        assertEquals(
            listOf(DurationPart(number = "48", unit = DurationUnit.MINUTE)),
            durationParts(48),
        )
    }

    // example 5: durationParts(59) => [{ number: "59", unit: "minute" }]
    @Test
    fun `example 5, durationParts(59)`() {
        assertEquals(
            listOf(DurationPart(number = "59", unit = DurationUnit.MINUTE)),
            durationParts(59),
        )
    }

    // example 6: durationParts(60) => [{ number: "1", unit: "hour" }, { number: "00", unit: "minute" }]
    @Test
    fun `example 6, durationParts(60)`() {
        assertEquals(
            listOf(
                DurationPart(number = "1", unit = DurationUnit.HOUR),
                DurationPart(number = "00", unit = DurationUnit.MINUTE),
            ),
            durationParts(60),
        )
    }

    // example 7: durationParts(67) => [{ number: "1", unit: "hour" }, { number: "07", unit: "minute" }]
    @Test
    fun `example 7, durationParts(67)`() {
        assertEquals(
            listOf(
                DurationPart(number = "1", unit = DurationUnit.HOUR),
                DurationPart(number = "07", unit = DurationUnit.MINUTE),
            ),
            durationParts(67),
        )
    }

    // example 8: durationParts(130) => [{ number: "2", unit: "hour" }, { number: "10", unit: "minute" }]
    @Test
    fun `example 8, durationParts(130)`() {
        assertEquals(
            listOf(
                DurationPart(number = "2", unit = DurationUnit.HOUR),
                DurationPart(number = "10", unit = DurationUnit.MINUTE),
            ),
            durationParts(130),
        )
    }

    // example 9: durationParts(1439) => [{ number: "23", unit: "hour" }, { number: "59", unit: "minute" }]
    @Test
    fun `example 9, durationParts(1439)`() {
        assertEquals(
            listOf(
                DurationPart(number = "23", unit = DurationUnit.HOUR),
                DurationPart(number = "59", unit = DurationUnit.MINUTE),
            ),
            durationParts(1439),
        )
    }

    // example 10: durationParts(1440) => [{ number: "1", unit: "day" }, { number: "0", unit: "hour" }]
    @Test
    fun `example 10, durationParts(1440)`() {
        assertEquals(
            listOf(
                DurationPart(number = "1", unit = DurationUnit.DAY),
                DurationPart(number = "0", unit = DurationUnit.HOUR),
            ),
            durationParts(1440),
        )
    }

    // example 11: durationParts(1620) => [{ number: "1", unit: "day" }, { number: "3", unit: "hour" }]
    @Test
    fun `example 11, durationParts(1620)`() {
        assertEquals(
            listOf(
                DurationPart(number = "1", unit = DurationUnit.DAY),
                DurationPart(number = "3", unit = DurationUnit.HOUR),
            ),
            durationParts(1620),
        )
    }

    // example 12: spokenParts(0) => []
    @Test
    fun `example 12, spokenParts(0)`() {
        assertEquals(emptyList<SpokenPart>(), spokenParts(0))
    }

    // example 13: spokenParts(1) => [{ count: 1, unit: "minute" }]
    @Test
    fun `example 13, spokenParts(1)`() {
        assertEquals(
            listOf(SpokenPart(count = 1, unit = DurationUnit.MINUTE)),
            spokenParts(1),
        )
    }

    // example 14: spokenParts(48) => [{ count: 48, unit: "minute" }]
    @Test
    fun `example 14, spokenParts(48)`() {
        assertEquals(
            listOf(SpokenPart(count = 48, unit = DurationUnit.MINUTE)),
            spokenParts(48),
        )
    }

    // example 15: spokenParts(120) => [{ count: 2, unit: "hour" }]
    @Test
    fun `example 15, spokenParts(120)`() {
        assertEquals(
            listOf(SpokenPart(count = 2, unit = DurationUnit.HOUR)),
            spokenParts(120),
        )
    }

    // example 16: spokenParts(130) => [{ count: 2, unit: "hour" }, { count: 10, unit: "minute" }]
    @Test
    fun `example 16, spokenParts(130)`() {
        assertEquals(
            listOf(
                SpokenPart(count = 2, unit = DurationUnit.HOUR),
                SpokenPart(count = 10, unit = DurationUnit.MINUTE),
            ),
            spokenParts(130),
        )
    }

    // example 17: spokenParts(1440) => [{ count: 1, unit: "day" }]
    @Test
    fun `example 17, spokenParts(1440)`() {
        assertEquals(
            listOf(SpokenPart(count = 1, unit = DurationUnit.DAY)),
            spokenParts(1440),
        )
    }

    // example 18: spokenParts(1620) => [{ count: 1, unit: "day" }, { count: 3, unit: "hour" }]
    @Test
    fun `example 18, spokenParts(1620)`() {
        assertEquals(
            listOf(
                SpokenPart(count = 1, unit = DurationUnit.DAY),
                SpokenPart(count = 3, unit = DurationUnit.HOUR),
            ),
            spokenParts(1620),
        )
    }
}
