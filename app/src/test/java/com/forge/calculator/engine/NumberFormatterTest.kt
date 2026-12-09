package com.forge.calculator.engine

import org.junit.Assert.assertEquals
import org.junit.Test

class NumberFormatterTest {

    @Test
    fun repeatingDecimalKeepsTenSignificantDigits() =
        assertEquals("0.3333333333", NumberFormatter.format(1.0 / 3.0))

    @Test
    fun integerHasNoDecimalPoint() =
        assertEquals("2", NumberFormatter.format(2.0))

    @Test
    fun floatingNoiseIsRoundedAway() =
        assertEquals("0.3", NumberFormatter.format(0.1 + 0.2))

    @Test
    fun notANumberShowsError() =
        assertEquals("错误", NumberFormatter.format(Double.NaN))

    @Test
    fun infinityShowsError() =
        assertEquals("错误", NumberFormatter.format(Double.POSITIVE_INFINITY))

    @Test
    fun zeroFormatsAsZero() =
        assertEquals("0", NumberFormatter.format(0.0))
}
