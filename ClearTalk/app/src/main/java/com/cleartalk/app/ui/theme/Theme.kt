package com.cleartalk.app.ui.theme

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

private val LightColorScheme = lightColorScheme(
    primary = SagePrimary,
    onPrimary = Color.White,
    primaryContainer = SageSoft,
    onPrimaryContainer = SageDark,
    secondary = AmberWarm,
    onSecondary = Color.White,
    secondaryContainer = AmberLight,
    onSecondaryContainer = AmberDark,
    tertiary = LavenderSoft,
    tertiaryContainer = LavenderLight,
    onTertiaryContainer = Color(0xFF3D3560),
    background = Cream,
    onBackground = WarmGray900,
    surface = WarmGray50,
    onSurface = WarmGray800,
    surfaceVariant = WarmGray100,
    onSurfaceVariant = WarmGray600,
    outline = WarmGray200,
    error = ErrorRose,
    onError = Color.White,
    errorContainer = ErrorRoseLight,
    onErrorContainer = Color(0xFF6B1A15)
)

private val DarkColorScheme = darkColorScheme(
    primary = SageLight,
    onPrimary = Color(0xFF1A3D35),
    primaryContainer = SageDark,
    onPrimaryContainer = SageSoft,
    secondary = AmberWarm,
    onSecondary = Color(0xFF2D1A08),
    secondaryContainer = AmberDark,
    onSecondaryContainer = AmberLight,
    tertiary = LavenderSoft,
    tertiaryContainer = Color(0xFF3D3560),
    onTertiaryContainer = LavenderLight,
    background = DarkSurface,
    onBackground = DarkOnSurface,
    surface = DarkSurfaceVariant,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceHigh,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = Color(0xFF4A4744),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6)
)

@Composable
fun ClearTalkTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Use background color for status bar — more immersive
            @Suppress("DEPRECATION")
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
