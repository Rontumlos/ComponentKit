package com.example.componentkit.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val LightColors = lightColorScheme(
    primary = Color(0xFF3C6090), onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD4E3FF), onPrimaryContainer = Color(0xFF224876),
    secondary = Color(0xFF545F71), onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD8E3F8), onSecondaryContainer = Color(0xFF3D4758),
    tertiary = Color(0xFF6E5676), onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFF7D8FF), onTertiaryContainer = Color(0xFF553F5D),
    error = Color(0xFFBA1A1A), onError = Color(0xFFFFFFFF),
    background = Color(0xFFF9F9FF), onBackground = Color(0xFF191C20),
    surface = Color(0xFFF9F9FF), onSurface = Color(0xFF191C20),
    surfaceVariant = Color(0xFFE0E2EC), onSurfaceVariant = Color(0xFF43474E),
    outline = Color(0xFF74777F), outlineVariant = Color(0xFFC3C6CF),
    surfaceContainerLow = Color(0xFFF3F3FA), surfaceContainer = Color(0xFFEDEDF4),
    surfaceContainerHighest = Color(0xFFE1E2E9)
)

val DarkColors = darkColorScheme(
    primary = Color(0xFFA6C8FF), onPrimary = Color(0xFF00315E),
    primaryContainer = Color(0xFF224876), onPrimaryContainer = Color(0xFFD4E3FF),
    secondary = Color(0xFFBCC7DC), onSecondary = Color(0xFF273141),
    secondaryContainer = Color(0xFF3D4758), onSecondaryContainer = Color(0xFFD8E3F8),
    tertiary = Color(0xFFDABDE2), onTertiary = Color(0xFF3D2946),
    tertiaryContainer = Color(0xFF553F5D), onTertiaryContainer = Color(0xFFF7D8FF),
    error = Color(0xFFFFB4AB), onError = Color(0xFF690005),
    background = Color(0xFF111318), onBackground = Color(0xFFE1E2E9),
    surface = Color(0xFF111318), onSurface = Color(0xFFE1E2E9),
    surfaceVariant = Color(0xFF43474E), onSurfaceVariant = Color(0xFFC3C6CF),
    outline = Color(0xFF8D9199), outlineVariant = Color(0xFF43474E),
    surfaceContainerLow = Color(0xFF191C20), surfaceContainer = Color(0xFF1D2024),
    surfaceContainerHighest = Color(0xFF32353A)
)