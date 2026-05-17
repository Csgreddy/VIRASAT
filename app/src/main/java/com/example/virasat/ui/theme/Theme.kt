package com.example.virasat.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Terracotta,
    secondary = Sandstone,
    tertiary = EarthyGreen,
    background = DeepBrown,
    surface = DeepBrown,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Terracotta,
    secondary = Sandstone,
    tertiary = EarthyGreen,
    background = Cream,
    surface = Cream,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = OnBackground,
    onSurface = OnSurface
)

@Composable
fun VIRASATTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}