package com.forge.calculator.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class EvaluatorTest {

    private fun calculate(expression: String, mode: AngleMode = AngleMode.DEG): Double =
        Evaluator.evaluate(expression, mode)

    private fun calculateText(expression: String, mode: AngleMode = AngleMode.DEG): String =
        NumberFormatter.format(calculate(expression, mode))

    @Test
    fun additionAndPrecedence() = assertEquals(7.0, calculate("1+2*3"), 1e-9)

    @Test
    fun parenthesesChangeOrder() = assertEquals(9.0, calculate("(1+2)*3"), 1e-9)

    @Test
    fun nestedParentheses() = assertEquals(2.0, calculate("((2))"), 1e-9)

    @Test
    fun decimalAdditionFormatsCleanly() = assertEquals("0.3", calculateText("0.1+0.2"))

    @Test
    fun unaryMinus() = assertEquals(2.0, calculate("-3+5"), 1e-9)

    @Test
    fun percentOfNumber() = assertEquals(0.5, calculate("50%"), 1e-9)

    @Test
    fun percentWithinSum() = assertEquals(2.5, calculate("2+50%"), 1e-9)

    @Test
    fun sinInDegrees() = assertEquals(0.5, calculate("sin(30)"), 1e-9)

    @Test
    fun cosInDegrees() = assertEquals(0.5, calculate("cos(60)"), 1e-9)

    @Test
    fun tanInDegrees() = assertEquals(1.0, calculate("tan(45)"), 1e-9)

    @Test
    fun sinInRadians() = assertEquals(1.0, calculate("sin(π/2)", AngleMode.RAD), 1e-9)

    @Test
    fun logBaseTen() = assertEquals(2.0, calculate("log(100)"), 1e-9)

    @Test
    fun naturalLog() = assertEquals(1.0, calculate("ln(e)"), 1e-9)

    @Test
    fun squareRootSymbol() = assertEquals(3.0, calculate("√(9)"), 1e-9)

    @Test
    fun sqrtKeyword() = assertEquals(3.0, calculate("sqrt(9)"), 1e-9)

    @Test
    fun squareSuffix() = assertEquals(9.0, calculate("3²"), 1e-9)

    @Test
    fun constantPi() = assertEquals("6.283185307", calculateText("2*π"))

    @Test
    fun divideByZeroFails() {
        assertThrows(CalcException::class.java) { calculate("1/0") }
    }

    @Test
    fun negativeSquareRootFails() {
        assertThrows(CalcException::class.java) { calculate("√(-1)") }
    }

    @Test
    fun emptyFunctionFails() {
        assertThrows(CalcException::class.java) { calculate("sin()") }
    }

    @Test
    fun trailingOperatorFails() {
        assertThrows(CalcException::class.java) { calculate("1+") }
    }

    @Test
    fun unclosedParenthesisFails() {
        assertThrows(CalcException::class.java) { calculate("((1)") }
    }

    @Test
    fun illegalCharacterFails() {
        assertThrows(CalcException::class.java) { calculate("1+@") }
    }
}
