package com.example.notes_app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = NotesYellow,
    onPrimary = Color.White,
    background = LightBackground,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black,
    surfaceVariant = LightGrey,
    onSurfaceVariant = GreyText,
    error = RedLight
)

private val DarkColors = darkColorScheme(
    primary = NotesYellowDark,
    onPrimary = Color.Black,
    background = Color.Black,
    onBackground = Color.White,
    surface = DarkCard,
    onSurface = Color.White,
    surfaceVariant = DarkGrey,
    onSurfaceVariant = GreyText,
    error = RedDark
)

@Composable
fun NOTES_APPTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
