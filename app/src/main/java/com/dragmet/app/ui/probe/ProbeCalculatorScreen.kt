package com.dragmet.app.ui.probe

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProbeCalculatorScreen() {

    var weight by remember { mutableStateOf("") }
    var sample by remember { mutableStateOf("") }
    var target by remember { mutableStateOf("") }

    var result by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {

        OutlinedTextField(weight, { weight = it }, label = { Text("Вес") })
        OutlinedTextField(sample, { sample = it }, label = { Text("Текущая проба") })
        OutlinedTextField(target, { target = it }, label = { Text("Нужная проба") })

        Spacer(Modifier.height(12.dp))

        Button(onClick = {
            val m = weight.toDoubleOrNull() ?: 0.0
            val p1 = sample.toDoubleOrNull() ?: 0.0
            val p2 = target.toDoubleOrNull() ?: 0.0

            val add = m * (p2 - p1) / (1000 - p2)

            result = "Добавить: $add г"
        }) {
            Text("Рассчитать")
        }

        Spacer(Modifier.height(12.dp))

        Text(result)
    }
}