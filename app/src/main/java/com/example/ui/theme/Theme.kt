package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
  primary = Primary67,
  onPrimary = OnPrimary,
  primaryContainer = PrimaryContainer,
  onPrimaryContainer = OnPrimaryContainer,
  secondaryContainer = SecondaryContainer,
  onSecondaryContainer = OnSecondaryContainer,
  surface = SurfaceLight,
  onSurface = OnSurfaceLight,
  surfaceVariant = SurfaceCard,
  onSurfaceVariant = SecondaryText,
  outline = BorderOutline,
  outlineVariant = BorderSubtle,
  errorContainer = ActiveBadgeBg,
  onErrorContainer = ActiveBadgeText
)

private val DarkColorScheme = darkColorScheme(
  primary = PrimaryContainer,
  onPrimary = OnPrimaryContainer,
  primaryContainer = Primary67,
  onPrimaryContainer = OnPrimary,
  secondaryContainer = OnSecondaryContainer,
  onSecondaryContainer = SecondaryContainer,
  surface = TerminalBg,
  onSurface = Color.White,
  surfaceVariant = Color(0xFF2B2930),
  onSurfaceVariant = Color(0xFFCAC4D0),
  outline = BorderOutline,
  outlineVariant = BorderSubtle
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false, // Set false to ensure custom Vibrant Palette styling applies consistently
  content: @Composable () -> Unit
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}

