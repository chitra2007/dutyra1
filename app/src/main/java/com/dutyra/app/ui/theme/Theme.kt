package com.dutyra.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Saffron = Color(0xFFE67E22)
val ChakraBlue = Color(0xFF1A3A6E)
val IndiaGreen = Color(0xFF138808)
val WarmBackground = Color(0xFFFDFBF7)
val CardSurface = Color(0xFFFFFFFF)

private val DutyraColorScheme = lightColorScheme(
    primary = ChakraBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCE4F5),
    onPrimaryContainer = Color(0xFF0D2144),
    secondary = Saffron,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE5CC),
    onSecondaryContainer = Color(0xFF5C2D00),
    tertiary = IndiaGreen,
    onTertiary = Color.White,
    background = WarmBackground,
    onBackground = Color(0xFF1C1B1F),
    surface = CardSurface,
    onSurface = Color(0xFF1C1B1F)
)

@Composable
fun DutyraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DutyraColorScheme,
        content = content
    )
}
