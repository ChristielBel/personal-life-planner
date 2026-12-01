package com.example.core_design.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = ForestGreen,
    onPrimary = SurfaceWhite,

    secondary = SageGreen,
    onSecondary = SurfaceWhite,

    tertiary = SoftOrange,
    onTertiary = TextPrimary,

    background = AppBackground,
    onBackground = TextPrimary,

    surface = SurfaceWhite,
    onSurface = TextPrimary,

    surfaceVariant = LightSage,
    onSurfaceVariant = TextSecondary,

    primaryContainer = LightSage,
    onPrimaryContainer = TextPrimary,

    secondaryContainer = LightSage,
    onSecondaryContainer = TextPrimary,

    tertiaryContainer = SoftOrange,
    onTertiaryContainer = TextPrimary,

    outline = BorderColor,
    outlineVariant = BorderColor,

    surfaceBright = SurfaceWhite,
    surfaceDim = LightSage,
    surfaceContainerLowest = SurfaceWhite,
    surfaceContainerLow = SurfaceWhite,
    surfaceContainer = AppBackground,
    surfaceContainerHigh = SurfaceWhite,
    surfaceContainerHighest = LightSage,

    inverseSurface = TextPrimary,
    inverseOnSurface = SurfaceWhite,
    inversePrimary = DarkPrimary
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkBackground,

    secondary = SageGreen,
    onSecondary = DarkBackground,

    tertiary = SoftOrange,
    onTertiary = DarkBackground,

    background = DarkBackground,
    onBackground = DarkTextPrimary,

    surface = DarkSurface,
    onSurface = DarkTextPrimary,

    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,

    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkTextPrimary,

    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkTextPrimary,

    tertiaryContainer = DarkTertiaryContainer,
    onTertiaryContainer = DarkTextPrimary,

    outline = DarkTextSecondary,
    outlineVariant = DarkOutlineVariant,

    surfaceBright = DarkSurfaceVariant,
    surfaceDim = DarkBackground,
    surfaceContainerLowest = DarkBackground,
    surfaceContainerLow = DarkSurface,
    surfaceContainer = DarkSurface,
    surfaceContainerHigh = DarkSurface,
    surfaceContainerHighest = DarkSurfaceVariant,

    inverseSurface = DarkTextPrimary,
    inverseOnSurface = DarkBackground,
    inversePrimary = ForestGreen
)

@Composable
fun PersonalLifePlannerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
