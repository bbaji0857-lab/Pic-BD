package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = PicRed,
    onPrimary = Color.White,
    primaryContainer = PicRedSoft,
    onPrimaryContainer = PicRedOnSoft,
    secondary = InkBlack,
    onSecondary = Color.White,
    secondaryContainer = ChipGraySurface,
    onSecondaryContainer = InkBlack,
    tertiary = PicRedDark,
    onTertiary = Color.White,
    background = PureWhite,
    onBackground = InkBlack,
    surface = PureWhite,
    onSurface = InkBlack,
    surfaceVariant = SoftGraySurface,
    onSurfaceVariant = SlateMuted,
    surfaceContainerLowest = PureWhite,
    surfaceContainerLow = SoftGraySurface,
    surfaceContainer = ChipGraySurface,
    surfaceContainerHigh = Color(0xFFE7E7E7),
    outline = SlateMuted,
    outlineVariant = HairlineGray
)

private val DarkColorScheme = darkColorScheme(
    primary = PicRed,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF5D000D),
    onPrimaryContainer = Color(0xFFFFD9DC),
    secondary = DarkTextPrimary,
    onSecondary = DarkBackground,
    secondaryContainer = DarkSurfaceVariant,
    onSecondaryContainer = DarkTextPrimary,
    tertiary = Color(0xFFFF5A6E),
    onTertiary = Color.White,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkBackground,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    surfaceContainerLowest = DarkBackground,
    surfaceContainerLow = DarkSurface,
    surfaceContainer = DarkSurfaceVariant,
    outline = DarkTextSecondary,
    outlineVariant = DarkOutline
)

@Composable
fun PicBdTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = PicBdTypography,
        shapes = PicBdShapes,
        content = content
    )
}
