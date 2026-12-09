package com.forge.calculator.ui

import androidx.lifecycle.SavedStateHandle
import com.forge.calculator.engine.AngleMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CalculatorViewModelTest {

    @Test
    fun keysBuildExpression() {
        val viewModel = CalculatorViewModel()
        listOf("1", "+", "2", "*", "3").forEach(viewModel::onKey)
        assertEquals("1+2*3", viewModel.uiState.value.expression)
    }

    @Test
    fun equalsComputesResult() {
        val viewModel = CalculatorViewModel()
        listOf("1", "+", "2", "*", "3").forEach(viewModel::onKey)
        viewModel.onEquals()
        assertEquals("7", viewModel.uiState.value.result)
        assertFalse(viewModel.uiState.value.isError)
    }

    @Test
    fun errorThenNextKeyRecovers() {
        val viewModel = CalculatorViewModel()
        listOf("1", "/", "0").forEach(viewModel::onKey)
        viewModel.onEquals()
        assertTrue(viewModel.uiState.value.isError)
        assertEquals("错误", viewModel.uiState.value.result)

        viewModel.onKey("5")
        assertFalse(viewModel.uiState.value.isError)
        assertEquals("5", viewModel.uiState.value.expression)
    }

    @Test
    fun backspaceRemovesLastCharacter() {
        val viewModel = CalculatorViewModel()
        listOf("1", "2", "3").forEach(viewModel::onKey)
        viewModel.onBackspace()
        assertEquals("12", viewModel.uiState.value.expression)
    }

    @Test
    fun clearResetsExpressionAndResult() {
        val viewModel = CalculatorViewModel()
        listOf("1", "+", "2").forEach(viewModel::onKey)
        viewModel.onEquals()
        viewModel.onClear()
        assertEquals("", viewModel.uiState.value.expression)
        assertEquals("", viewModel.uiState.value.result)
    }

    @Test
    fun operatorAfterResultContinuesFromResult() {
        val viewModel = CalculatorViewModel()
        listOf("1", "+", "2").forEach(viewModel::onKey)
        viewModel.onEquals()
        viewModel.onKey("*")
        assertEquals("3*", viewModel.uiState.value.expression)
    }

    @Test
    fun angleModeToggles() {
        val viewModel = CalculatorViewModel()
        assertEquals(AngleMode.DEG, viewModel.uiState.value.angleMode)
        viewModel.onToggleAngleMode()
        assertEquals(AngleMode.RAD, viewModel.uiState.value.angleMode)
    }

    @Test
    fun stateIsRestoredFromSavedStateHandle() {
        val handle = SavedStateHandle()
        val first = CalculatorViewModel(handle)
        listOf("1", "+", "2").forEach(first::onKey)
        first.onEquals()

        val restored = CalculatorViewModel(handle)
        assertEquals("1+2", restored.uiState.value.expression)
        assertEquals("3", restored.uiState.value.result)
    }
}
