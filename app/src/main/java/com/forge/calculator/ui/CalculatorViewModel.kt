package com.forge.calculator.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.forge.calculator.engine.AngleMode
import com.forge.calculator.engine.CalcException
import com.forge.calculator.engine.Evaluator
import com.forge.calculator.engine.NumberFormatter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CalculatorViewModel(
    private val savedStateHandle: SavedStateHandle = SavedStateHandle()
) : ViewModel() {

    private val _uiState = MutableStateFlow(restoreState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    private var lastResultValue: Double? = savedStateHandle.get<Double>(KEY_LAST_RESULT)

    fun onKey(symbol: String) {
        val state = _uiState.value
        var expression = state.expression
        var result = state.result
        var isError = state.isError
        var previousResult = lastResultValue

        if (isError) {
            expression = ""
            result = ""
            isError = false
            previousResult = null
        }

        if (previousResult != null) {
            expression = if (symbol in CONTINUATION_OPERATORS) {
                NumberFormatter.format(previousResult) + symbol
            } else {
                symbol
            }
            result = ""
            previousResult = null
        } else {
            expression += symbol
        }

        lastResultValue = previousResult
        update(expression, result, state.angleMode, isError)
    }

    fun onEquals() {
        val state = _uiState.value
        if (state.expression.isBlank()) return
        try {
            val value = Evaluator.evaluate(state.expression, state.angleMode)
            lastResultValue = value
            update(state.expression, NumberFormatter.format(value), state.angleMode, false)
        } catch (_: CalcException) {
            lastResultValue = null
            update(state.expression, "错误", state.angleMode, true)
        }
    }

    fun onClear() {
        lastResultValue = null
        update("", "", _uiState.value.angleMode, false)
    }

    fun onBackspace() {
        val state = _uiState.value
        val expression = if (state.isError) "" else state.expression.dropLast(1)
        lastResultValue = null
        update(expression, "", state.angleMode, false)
    }

    fun onToggleAngleMode() {
        val state = _uiState.value
        val next = if (state.angleMode == AngleMode.DEG) AngleMode.RAD else AngleMode.DEG
        update(state.expression, state.result, next, state.isError)
    }

    private fun update(expression: String, result: String, angleMode: AngleMode, isError: Boolean) {
        _uiState.value = CalculatorUiState(expression, result, angleMode, isError)
        savedStateHandle[KEY_EXPRESSION] = expression
        savedStateHandle[KEY_RESULT] = result
        savedStateHandle[KEY_ANGLE_MODE] = angleMode.name
        savedStateHandle[KEY_IS_ERROR] = isError
        val previousResult = lastResultValue
        if (previousResult != null) {
            savedStateHandle[KEY_LAST_RESULT] = previousResult
        } else {
            savedStateHandle.remove<Double>(KEY_LAST_RESULT)
        }
    }

    private fun restoreState(): CalculatorUiState {
        val storedMode = savedStateHandle.get<String>(KEY_ANGLE_MODE)
        val angleMode = storedMode
            ?.let { runCatching { AngleMode.valueOf(it) }.getOrNull() }
            ?: AngleMode.DEG
        return CalculatorUiState(
            expression = savedStateHandle.get<String>(KEY_EXPRESSION) ?: "",
            result = savedStateHandle.get<String>(KEY_RESULT) ?: "",
            angleMode = angleMode,
            isError = savedStateHandle.get<Boolean>(KEY_IS_ERROR) ?: false
        )
    }

    companion object {
        private const val KEY_EXPRESSION = "expression"
        private const val KEY_RESULT = "result"
        private const val KEY_ANGLE_MODE = "angleMode"
        private const val KEY_IS_ERROR = "isError"
        private const val KEY_LAST_RESULT = "lastResult"
        private val CONTINUATION_OPERATORS = setOf("+", "-", "*", "/", "%", "²")
    }
}
