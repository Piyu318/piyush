package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ElegantDarkColorScheme = darkColorScheme(
    primary = EarthPrimary,
    onPrimary = EarthOnPrimary,
    primaryContainer = EarthPrimaryContainer,
    onPrimaryContainer = EarthOnPrimaryContainer,
    inversePrimary = Color(0xFF6750A4),
    secondary = SkySecondary,
    onSecondary = SkyOnSecondary,
    secondaryContainer = SkySecondaryContainer,
    onSecondaryContainer = SkyOnSecondaryContainer,
    tertiary = SoilTertiary,
    onTertiary = SoilOnTertiary,
    tertiaryContainer = SoilTertiaryContainer,
    onTertiaryContainer = SoilOnTertiaryContainer,
    background = AgriSurface,
    onBackground = AgriOnSurface,
    surface = AgriSurfaceVariant,
    onSurface = AgriOnSurface,
    surfaceVariant = AgriSurfaceContainerHigh,
    onSurfaceVariant = AgriOnSurfaceVariant,
    surfaceContainerLowest = AgriSurfaceContainerLowest,
    surfaceContainerLow = AgriSurfaceContainerLow,
    surfaceContainer = AgriSurfaceContainer,
    surfaceContainerHigh = AgriSurfaceContainerHigh,
    surfaceContainerHighest = AgriSurfaceContainerHighest,
    outline = AgriOutline,
    outlineVariant = AgriOutlineVariant,
    error = AgriError,
    onError = AgriOnError,
    errorContainer = AgriErrorContainer,
    onErrorContainer = AgriOnErrorContainer
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ElegantDarkColorScheme,
        typography = AgriTypography,
        content = content
    )
}
