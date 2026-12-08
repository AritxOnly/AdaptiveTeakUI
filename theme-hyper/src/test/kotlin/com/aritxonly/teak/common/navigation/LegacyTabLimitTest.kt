package com.aritxonly.teak.common.navigation

import org.junit.Test
import org.junit.Assert.assertEquals

class LegacyTabLimitTest {
    @Test fun limitsRoundDownAndStayPositive() {
        assertEquals(3, normalizedTabLimit(4))
        assertEquals(3, normalizedTabLimit(3))
        assertEquals(1, normalizedTabLimit(0))
        assertEquals(1, normalizedTabLimit(Int.MIN_VALUE))
    }
}
