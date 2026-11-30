package com.sakuusaha.pos

import org.junit.Assert.assertEquals
import org.junit.Test

class SmokeUnitTest {
    @Test
    fun exactCurrencyIntegerAdditionAvoidsFloatDrift() {
        val indomieSellPriceIdr = 3_500L
        val quantity = 3L
        assertEquals(10_500L, indomieSellPriceIdr * quantity)
    }
}
