package com.forge.calculator.engine

class Parser(
    private val tokens: List<Token>,
    private val angleMode: AngleMode
) {

    private var pos = 0

    fun parse(): Double {
        val result = parseExpression()
        if (pos != tokens.size) throw CalcException("多余输入")
        return result
    }

    private fun peek(): Token? = tokens.getOrNull(pos)

    private fun advance(): Token = tokens.getOrNull(pos++) ?: throw CalcException("表达式不完整")

    private fun parseExpression(): Double {
        var value = parseTerm()
        while (true) {
            when (peek()) {
                Token.Plus -> { pos++; value += parseTerm() }
                Token.Minus -> { pos++; value -= parseTerm() }
                else -> return value
            }
        }
    }

    private fun parseTerm(): Double {
        var value = parseUnary()
        while (true) {
            when (peek()) {
                Token.Star -> { pos++; value *= parseUnary() }
                Token.Slash -> {
                    pos++
                    val divisor = parseUnary()
                    if (divisor == 0.0) throw CalcException("除数不能为零")
                    value /= divisor
                }
                else -> return value
            }
        }
    }

    private fun parseUnary(): Double {
        return when (peek()) {
            Token.Minus -> { pos++; -parseUnary() }
            Token.Plus -> { pos++; parseUnary() }
            else -> parsePostfix()
        }
    }

    private fun parsePostfix(): Double {
        var value = parsePrimary()
        while (true) {
            when (peek()) {
                Token.Percent -> { pos++; value /= 100.0 }
                Token.Square -> { pos++; value *= value }
                else -> return value
            }
        }
    }

    private fun parsePrimary(): Double {
        return when (val token = advance()) {
            is Token.Number -> token.value
            Token.Pi -> Math.PI
            Token.EulerE -> Math.E
            Token.LParen -> {
                val value = parseExpression()
                if (advance() != Token.RParen) throw CalcException("括号不匹配")
                value
            }
            is Token.Function -> {
                if (advance() != Token.LParen) throw CalcException("函数缺少括号")
                val arg = parseExpression()
                if (advance() != Token.RParen) throw CalcException("括号不匹配")
                applyFunction(token.name, arg)
            }
            else -> throw CalcException("非法表达式")
        }
    }

    private fun applyFunction(name: String, arg: Double): Double = when (name) {
        "sin" -> Math.sin(toRadians(arg))
        "cos" -> Math.cos(toRadians(arg))
        "tan" -> {
            val radians = toRadians(arg)
            val cosine = Math.cos(radians)
            if (Math.abs(cosine) < 1e-12) throw CalcException("未定义")
            Math.sin(radians) / cosine
        }
        "log" -> {
            if (arg <= 0.0) throw CalcException("定义域错误")
            Math.log10(arg)
        }
        "ln" -> {
            if (arg <= 0.0) throw CalcException("定义域错误")
            Math.log(arg)
        }
        "sqrt" -> {
            if (arg < 0.0) throw CalcException("负数开方")
            Math.sqrt(arg)
        }
        else -> throw CalcException("未知函数: $name")
    }

    private fun toRadians(value: Double): Double =
        if (angleMode == AngleMode.DEG) Math.toRadians(value) else value
}
