package com.kreggscode.russianalphabets.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Russian-themed colors
val RussianRed = Color(0xFFD52B1E)
val RussianBlue = Color(0xFF0039A6)
val RussianWhite = Color(0xFFFFFFFF)

// Premium gradient colors
val Indigo = Color(0xFF6366F1)
val Purple = Color(0xFF8B5CF6)
val Pink = Color(0xFFEC4899)
val Teal = Color(0xFF14B8A6)

private val DarkColorScheme = darkColorScheme(
    primary = Indigo,
    secondary = Purple,
    tertiary = Pink,
    background = Color(0xFF0A0E27),
    surface = Color(0xFF1A1F3A),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White,
)

private val LightColorScheme = lightColorScheme(
    primary = Indigo,
    secondary = Purple,
    tertiary = Pink,
    background = Color(0xFFF5F7FA),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1A1F3A),
    onSurface = Color(0xFF1A1F3A),
)

@Composable
fun RussianAlphabetsAITheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Transparent.toArgb()
            window.navigationBarColor = Color.Transparent.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
