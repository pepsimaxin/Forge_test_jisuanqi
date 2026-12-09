package com.forge.calculator.engine

object Evaluator {

    fun evaluate(expression: String, angleMode: AngleMode = AngleMode.DEG): Double {
        if (expression.isBlank()) throw CalcException("空表达式")
        val tokens = Tokenizer.tokenize(expression)
        if (tokens.isEmpty()) throw CalcException("空表达式")
        val result = Parser(tokens, angleMode).parse()
        if (result.isNaN() || result.isInfinite()) throw CalcException("结果无效")
        return result
    }
}
