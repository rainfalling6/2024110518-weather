package com.example.a2024110518.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = WeatherBlue,
    onPrimary = Color.White,
    primaryContainer = WeatherBlueContainer,
    onPrimaryContainer = WeatherBlueDark,
    secondary = WeatherSky,
    onSecondary = Color.White,
    tertiary = WeatherTeal,
    background = WeatherBackground,
    onBackground = WeatherInk,
    surface = Color.White,
    onSurface = WeatherInk,
    surfaceVariant = Color(0xFFE3EEF9),
    onSurfaceVariant = WeatherInkSoft
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF90CAF9),
    onPrimary = Color(0xFF06283D),
    secondary = Color(0xFF81D4FA),
    tertiary = Color(0xFF80CBC4),
    background = Color(0xFF0B1220),
    onBackground = Color(0xFFE3F2FD),
    surface = Color(0xFF121A2B),
    onSurface = Color(0xFFE3F2FD),
    surfaceVariant = Color(0xFF1E2A3D),
    onSurfaceVariant = Color(0xFFB7C9DD)
)

@Composable
fun 李逸凡2024110518Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
