package com.example.harithon.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ColorScheme = lightColorScheme(
    primary = Forest,
    secondary = Tomato,
    tertiary = Lemon,
    primaryContainer = Mist,
    secondaryContainer = Blush,
    background = Paper,
    surface = Paper,
    surfaceContainer = Paper,
    onPrimary = Paper,
    onSecondary = Paper,
    onPrimaryContainer = Ink,
    onSecondaryContainer = Ink,
    onBackground = Ink,
    onSurface = Ink
)

@Composable
fun HarithonTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColorScheme,
        typography = Typography,
        content = content
    )
}
