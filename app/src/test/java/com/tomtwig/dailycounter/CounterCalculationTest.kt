package com.tomtwig.dailycounter

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class CounterCalculationTest {

    @Test
    fun `today minus today is zero days`() {
        val today = LocalDate.of(2026, 5, 28)
        assertEquals(0L, ChronoUnit.DAYS.between(today, today))
    }

    @Test
    fun `seven days ago is seven`() {
        val today = LocalDate.of(2026, 5, 28)
        val start = today.minusDays(7)
        assertEquals(7L, ChronoUnit.DAYS.between(start, today))
    }

    @Test
    fun `future start date yields negative which app clamps to zero`() {
        val today = LocalDate.of(2026, 5, 28)
        val start = today.plusDays(3)
        val raw = ChronoUnit.DAYS.between(start, today)
        assertEquals(-3L, raw)
        assertEquals(0L, raw.coerceAtLeast(0L))
    }
}
