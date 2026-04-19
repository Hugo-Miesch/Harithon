package com.example.harithon.presentation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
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

private val DarkColorScheme = darkColorScheme(
    primary = Leaf,
    secondary = Tomato,
    tertiary = Lemon,
    primaryContainer = Forest,
    secondaryContainer = Tomato,
    background = Ink,
    surface = Color(0xFF1F1F1F),
    surfaceContainer = Color(0xFF2A2A2A),
    onPrimary = Paper,
    onSecondary = Paper,
    onPrimaryContainer = Paper,
    onSecondaryContainer = Paper,
    onBackground = Paper,
    onSurface = Paper
)

@Composable
fun HarithonTheme(content: @Composable () -> Unit) {
    val isDarkMode = isSystemInDarkTheme()
    val colorScheme = if (isDarkMode) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
