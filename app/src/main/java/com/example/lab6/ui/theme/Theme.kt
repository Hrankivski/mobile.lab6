package com.example.lab6.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    primary = md_theme_primary,
    onPrimary = md_theme_onPrimary,
    background = md_theme_background,
    surface = md_theme_surface,
    onSurface = md_theme_onSurface
)

@Composable
fun Lab6Theme(content: @Composable () -> Unit) {
    val darkTheme = true // фіксовано темна тема, як у попередній роботі
    MaterialTheme(
        colorScheme = DarkColors,
        typography = Typography,
        content = content
    )
}
