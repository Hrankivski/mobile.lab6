package com.example.lab6.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab6.components.InputField
import com.example.lab6.components.ResultCard
import com.example.lab6.logic.*

@Composable
fun CalculatorScreen(onBack: () -> Unit) {
    val scroll = rememberScrollState()

    var krShchitText by remember { mutableStateOf("1.25") }    // Kr для ШР
    var krWorkshopText by remember { mutableStateOf("0.70") }  // Kr для цеху
    var ko10Text by remember { mutableStateOf("0.70") }        // Ko для 10 кВ

    var result by remember { mutableStateOf<FullCalculationResult?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Розрахунок навантажень цеху (варіант 7)", style = MaterialTheme.typography.titleLarge)

        Text("Коефіцієнти для розрахунків", style = MaterialTheme.typography.titleMedium)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            InputField(
                label = "Kr для ШР (табл. 6.3)",
                value = krShchitText,
                onValueChange = { krShchitText = it },
                numeric = true
            )
            InputField(
                label = "Kr для цеху (табл. 6.4)",
                value = krWorkshopText,
                onValueChange = { krWorkshopText = it },
                numeric = true
            )
            InputField(
                label = "Kо для шин 10 кВ (табл. 6.5)",
                value = ko10Text,
                onValueChange = { ko10Text = it },
                numeric = true
            )
        }

        Divider()

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = {
                    val receivers = ExampleData.receiversForVariant7()
                    val krSh = Validation.toDoubleOrZero(krShchitText)
                    val krWs = Validation.toDoubleOrZero(krWorkshopText)
                    val ko = Validation.toDoubleOrZero(ko10Text)

                    result = LoadCalculator.calculateAll(receivers, krSh, krWs, ko)
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Розрахувати")
            }

            Button(onClick = onBack, modifier = Modifier.weight(1f)) {
                Text("Назад")
            }
        }

        Spacer(Modifier.height(8.dp))

        result?.let { res ->
            ResultCard(
                title = "Обрахунки (узагальнено)",
                lines = res.textDetails.split('\n')
            )
        } ?: run {
            ResultCard(
                title = "Обрахунки",
                lines = listOf("Натисніть «Розрахувати», щоб отримати результати.")
            )
        }
    }
}
