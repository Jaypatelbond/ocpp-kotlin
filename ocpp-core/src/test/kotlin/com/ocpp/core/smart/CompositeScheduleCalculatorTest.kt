package com.ocpp.core.smart

import org.junit.Assert.assertEquals
import org.junit.Test

class CompositeScheduleCalculatorTest {
    @Test
    fun testCalculatorBasicLimit() {
        val calculator = CompositeScheduleCalculator()
        val period = ChargingSchedulePeriod(0, 16.0)
        val schedule = ChargingSchedule(3600, 1000L, "A", listOf(period))
        val profile = ChargingProfile(1, 0, "TxProfile", schedule)

        val limit = calculator.calculateCompositeLimit(listOf(profile), 1500L)
        assertEquals(16.0, limit, 0.01)
    }

    @Test
    fun testCalculatorDefaultLimitWhenEmpty() {
        val calculator = CompositeScheduleCalculator()
        val limit = calculator.calculateCompositeLimit(emptyList(), 1500L, 32.0)
        assertEquals(32.0, limit, 0.01)
    }
}
