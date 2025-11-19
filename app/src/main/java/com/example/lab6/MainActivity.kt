package com.example.lab6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import com.example.lab6.screens.CalculatorScreen
import com.example.lab6.screens.HomeScreen
import com.example.lab6.ui.theme.Lab6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab6Theme {
                var screen by remember { mutableStateOf("home") }

                Surface(color = MaterialTheme.colorScheme.background) {
                    when (screen) {
                        "home" -> HomeScreen(onNavigate = { screen = "calculator" })
                        "calculator" -> CalculatorScreen(onBack = { screen = "home" })
                    }
                }
            }
        }
    }
}
