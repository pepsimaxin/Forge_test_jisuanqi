package com.forge.calculator.engine

import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode

object NumberFormatter {

    private const val SIGNIFICANT_DIGITS = 10

    fun format(value: Double): String {
        if (value.isNaN() || value.isInfinite()) return "错误"
        if (value == 0.0) return "0"
        val rounded = BigDecimal(value)
            .round(MathContext(SIGNIFICANT_DIGITS, RoundingMode.HALF_UP))
        return rounded.stripTrailingZeros().toPlainString()
    }
}
