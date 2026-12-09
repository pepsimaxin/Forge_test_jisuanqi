package com.forge.calculator.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.forge.calculator.engine.AngleMode

@Composable
fun ScienceKeypad(
    angleMode: AngleMode,
    onKey: (String) -> Unit,
    onToggleAngleMode: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("sin", Modifier.weight(1f).fillMaxHeight()) { onKey("sin(") }
            CalcButton("cos", Modifier.weight(1f).fillMaxHeight()) { onKey("cos(") }
            CalcButton("tan", Modifier.weight(1f).fillMaxHeight()) { onKey("tan(") }
            CalcButton("log", Modifier.weight(1f).fillMaxHeight()) { onKey("log(") }
            CalcButton("ln", Modifier.weight(1f).fillMaxHeight()) { onKey("ln(") }
        }
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("√", Modifier.weight(1f).fillMaxHeight()) { onKey("√(") }
            CalcButton("x²", Modifier.weight(1f).fillMaxHeight()) { onKey("²") }
            CalcButton("π", Modifier.weight(1f).fillMaxHeight()) { onKey("π") }
            CalcButton("e", Modifier.weight(1f).fillMaxHeight()) { onKey("e") }
            CalcButton(
                label = if (angleMode == AngleMode.DEG) "DEG" else "RAD",
                modifier = Modifier.weight(1f).fillMaxHeight(),
                onClick = onToggleAngleMode
            )
        }
    }
}
