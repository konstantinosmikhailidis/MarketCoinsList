package com.example.marketcoinslist.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

val DarkColorScheme = darkColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    secondary = Secondary,
    background = BackgroundDark,
    surface = SurfaceDark,
    surfaceVariant = SurfaceHighlightDark,
    onBackground = TextSurface,
    onSurface = TextSurface,
    onSurfaceVariant = TextSurfaceVariant,
    surfaceContainer = SurfaceDark,
    surfaceContainerHigh = SurfaceHighlightDark,
    outline = Outline
)

@Composable
fun CoinTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}