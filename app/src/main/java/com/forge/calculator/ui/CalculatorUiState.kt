package com.forge.calculator.ui

import com.forge.calculator.engine.AngleMode

data class CalculatorUiState(
    val expression: String = "",
    val result: String = "",
    val angleMode: AngleMode = AngleMode.DEG,
    val isError: Boolean = false
)
