package com.example.billreminder.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Primary,
    onPrimary = Color.White,
    secondary = Secondary,
    onSecondary = Color.White,
    tertiary = Tertiary,
    onTertiary = Color.Black,
    background = Background,
    onBackground = Color(0xFF111111),
    surface = Surface,
    onSurface = Color(0xFF111111),
    error = Error
)

private val DarkColors = darkColorScheme(
    primary = Primary,
    onPrimary = Color.White,
    secondary = Secondary,
    onSecondary = Color.Black,
    tertiary = Tertiary,
    onTertiary = Color.Black,
    background = Color(0xFF0F1115),
    onBackground = Color(0xFFECECEC),
    surface = Color(0xFF151821),
    onSurface = Color(0xFFECECEC),
    error = Error
)

@Composable
fun BillReminderTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
