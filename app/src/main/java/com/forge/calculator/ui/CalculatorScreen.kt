package com.forge.calculator.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.forge.calculator.ui.components.DisplayArea
import com.forge.calculator.ui.components.ScienceKeypad
import com.forge.calculator.ui.components.StandardKeypad

@Composable
fun CalculatorApp(viewModel: CalculatorViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        if (isLandscape) {
            Row(
                modifier = Modifier.fillMaxSize().padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DisplayArea(
                    expression = state.expression,
                    result = state.result,
                    isError = state.isError,
                    modifier = Modifier.weight(1f).fillMaxHeight()
                )
                Column(
                    modifier = Modifier.weight(1.4f).fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ScienceKeypad(
                        angleMode = state.angleMode,
                        onKey = viewModel::onKey,
                        onToggleAngleMode = viewModel::onToggleAngleMode,
                        modifier = Modifier.weight(0.8f).fillMaxWidth()
                    )
                    StandardKeypad(
                        onKey = viewModel::onKey,
                        onEquals = viewModel::onEquals,
                        onClear = viewModel::onClear,
                        onBackspace = viewModel::onBackspace,
                        modifier = Modifier.weight(2.2f).fillMaxWidth()
                    )
                }
            }
        } else {
            Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                DisplayArea(
                    expression = state.expression,
                    result = state.result,
                    isError = state.isError,
                    modifier = Modifier.weight(0.8f).fillMaxWidth()
                )
                StandardKeypad(
                    onKey = viewModel::onKey,
                    onEquals = viewModel::onEquals,
                    onClear = viewModel::onClear,
                    onBackspace = viewModel::onBackspace,
                    modifier = Modifier.weight(2.2f).fillMaxWidth()
                )
            }
        }
    }
}
