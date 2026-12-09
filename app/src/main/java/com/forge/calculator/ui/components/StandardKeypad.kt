package com.forge.calculator.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StandardKeypad(
    onKey: (String) -> Unit,
    onEquals: () -> Unit,
    onClear: () -> Unit,
    onBackspace: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("AC", Modifier.weight(1f).fillMaxHeight(), onClear)
            CalcButton("(", Modifier.weight(1f).fillMaxHeight()) { onKey("(") }
            CalcButton(")", Modifier.weight(1f).fillMaxHeight()) { onKey(")") }
            CalcButton("⌫", Modifier.weight(1f).fillMaxHeight(), onBackspace)
        }
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("7", Modifier.weight(1f).fillMaxHeight()) { onKey("7") }
            CalcButton("8", Modifier.weight(1f).fillMaxHeight()) { onKey("8") }
            CalcButton("9", Modifier.weight(1f).fillMaxHeight()) { onKey("9") }
            CalcButton("÷", Modifier.weight(1f).fillMaxHeight()) { onKey("/") }
        }
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("4", Modifier.weight(1f).fillMaxHeight()) { onKey("4") }
            CalcButton("5", Modifier.weight(1f).fillMaxHeight()) { onKey("5") }
            CalcButton("6", Modifier.weight(1f).fillMaxHeight()) { onKey("6") }
            CalcButton("×", Modifier.weight(1f).fillMaxHeight()) { onKey("*") }
        }
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("1", Modifier.weight(1f).fillMaxHeight()) { onKey("1") }
            CalcButton("2", Modifier.weight(1f).fillMaxHeight()) { onKey("2") }
            CalcButton("3", Modifier.weight(1f).fillMaxHeight()) { onKey("3") }
            CalcButton("−", Modifier.weight(1f).fillMaxHeight()) { onKey("-") }
        }
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("%", Modifier.weight(1f).fillMaxHeight()) { onKey("%") }
            CalcButton("0", Modifier.weight(1f).fillMaxHeight()) { onKey("0") }
            CalcButton(".", Modifier.weight(1f).fillMaxHeight()) { onKey(".") }
            CalcButton("+", Modifier.weight(1f).fillMaxHeight()) { onKey("+") }
        }
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CalcButton("=", Modifier.weight(1f).fillMaxHeight(), onEquals)
        }
    }
}
