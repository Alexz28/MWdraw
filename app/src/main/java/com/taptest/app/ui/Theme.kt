package com.taptest.app.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Background = Color(0xFF0A0A0F)
val SurfaceDark = Color(0xFF14141C)
val Accent = Color(0xFF8B7BFF)
val OnAccent = Color(0xFF0A0A0F)
val TextPrimary = Color(0xFFECECF1)
val TextMuted = Color(0xFF8A8A98)

private val TapDarkColors = darkColorScheme(
    primary = Accent,
    onPrimary = OnAccent,
    background = Background,
    onBackground = TextPrimary,
    surface = SurfaceDark,
    onSurface = TextPrimary,
    onSurfaceVariant = TextMuted,
)

@Composable
fun TapTestTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = TapDarkColors, content = content)
}
