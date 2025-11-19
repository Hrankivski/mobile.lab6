package com.example.lab6.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(onNavigate: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Калькулятор електричних навантажень цехової мережі (метод впорядкованих діаграм)",
            style = MaterialTheme.typography.bodyLarge
        )

        Card(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Практична робота 6", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Розрахунок силових навантажень цеху за даними контрольного прикладу"
                )
                Button(onClick = onNavigate, modifier = Modifier.fillMaxWidth()) {
                    Text("Перейти до калькулятора")
                }
            }
        }
    }
}
