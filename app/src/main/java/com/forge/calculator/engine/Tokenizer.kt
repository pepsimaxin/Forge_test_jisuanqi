package com.forge.calculator.engine

sealed class Token {
    data class Number(val value: Double) : Token()
    data class Function(val name: String) : Token()
    data object Plus : Token()
    data object Minus : Token()
    data object Star : Token()
    data object Slash : Token()
    data object LParen : Token()
    data object RParen : Token()
    data object Percent : Token()
    data object Square : Token()
    data object Pi : Token()
    data object EulerE : Token()
}

object Tokenizer {

    private val FUNCTIONS = setOf("sin", "cos", "tan", "log", "ln", "sqrt")

    fun tokenize(input: String): List<Token> {
        val tokens = mutableListOf<Token>()
        var i = 0
        while (i < input.length) {
            val c = input[i]
            when {
                c.isWhitespace() -> i++

                c in '0'..'9' || c == '.' -> {
                    val start = i
                    var dots = 0
                    while (i < input.length && (input[i] in '0'..'9' || input[i] == '.')) {
                        if (input[i] == '.') dots++
                        i++
                    }
                    if (dots > 1) throw CalcException("非法数字")
                    val value = input.substring(start, i).toDoubleOrNull() ?: throw CalcException("非法数字")
                    tokens.add(Token.Number(value))
                }

                c == '+' -> { tokens.add(Token.Plus); i++ }
                c == '-' || c == '\u2212' -> { tokens.add(Token.Minus); i++ }
                c == '*' || c == '×' -> { tokens.add(Token.Star); i++ }
                c == '/' || c == '÷' -> { tokens.add(Token.Slash); i++ }
                c == '(' -> { tokens.add(Token.LParen); i++ }
                c == ')' -> { tokens.add(Token.RParen); i++ }
                c == '%' -> { tokens.add(Token.Percent); i++ }
                c == '²' -> { tokens.add(Token.Square); i++ }
                c == 'π' -> { tokens.add(Token.Pi); i++ }
                c == '√' -> { tokens.add(Token.Function("sqrt")); i++ }

                c.isLetter() -> {
                    val start = i
                    while (i < input.length && input[i].isLetter()) i++
                    val name = input.substring(start, i)
                    when {
                        name == "e" -> tokens.add(Token.EulerE)
                        name in FUNCTIONS -> tokens.add(Token.Function(name))
                        else -> throw CalcException("未知函数: $name")
                    }
                }

                else -> throw CalcException("非法字符: $c")
            }
        }
        return tokens
    }
}
