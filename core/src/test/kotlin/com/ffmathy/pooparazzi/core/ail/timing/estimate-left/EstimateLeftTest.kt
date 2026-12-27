// ail-derived-from: EstimateLeft@3332a8b72f613e1f
package com.ffmathy.pooparazzi.core.ail.timing.estimateleft

import org.junit.Assert.assertEquals
import org.junit.Test

// The JVM allows neither ":" nor ">" in a method name, so "example <n>: <a> => <b>" is written "example <n>, <a> = <b>".
class EstimateLeftTest {
    @Test
    fun `example 1, estimateState(1000000, 1000000) = now`() {
        assertEquals(EstimateState.NOW, estimateState(1_000_000L, 1_000_000L))
    }

    @Test
    fun `example 2, estimateState(1000000, 2000000) = now`() {
        assertEquals(EstimateState.NOW, estimateState(1_000_000L, 2_000_000L))
    }

    @Test
    fun `example 3, estimateState(1000000, 700001) = soon`() {
        assertEquals(EstimateState.SOON, estimateState(1_000_000L, 700_001L))
    }

    @Test
    fun `example 4, estimateState(1000000, 700000) = in`() {
        assertEquals(EstimateState.IN, estimateState(1_000_000L, 700_000L))
    }

    @Test
    fun `example 5, estimateLeftMillis(1000000, 700000) = 300000`() {
        assertEquals(300_000L, estimateLeftMillis(1_000_000L, 700_000L))
    }

    @Test
    fun `example 6, estimateLeftMillis(10800000, 0) = 10800000`() {
        assertEquals(10_800_000L, estimateLeftMillis(10_800_000L, 0L))
    }

    @Test
    fun `example 7, estimateLeftMillis(10800001, 0) = 11100000`() {
        assertEquals(11_100_000L, estimateLeftMillis(10_800_001L, 0L))
    }

    @Test
    fun `example 8, estimateLeftMillis(1000000, 900000) = 0`() {
        assertEquals(0L, estimateLeftMillis(1_000_000L, 900_000L))
    }

    @Test
    fun `example 9, estimateLeftMillis(1000000, 1000000) = 0`() {
        assertEquals(0L, estimateLeftMillis(1_000_000L, 1_000_000L))
    }

    @Test
    fun `example 10, estimateClock(150000) = 300000`() {
        assertEquals(300_000L, estimateClock(150_000L))
    }

    @Test
    fun `example 11, estimateClock(149999) = 0`() {
        assertEquals(0L, estimateClock(149_999L))
    }

    @Test
    fun `example 12, estimateClock(1800000) = 1800000`() {
        assertEquals(1_800_000L, estimateClock(1_800_000L))
    }
}
