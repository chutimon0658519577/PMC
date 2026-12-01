package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val ClinicalLightColorScheme =
  lightColorScheme(
    primary = TealPrimary,
    onPrimary = Color.White,
    primaryContainer = TealContainer,
    onPrimaryContainer = OnTealContainer,
    secondary = TealSecondary,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE2E8F0),
    onSecondaryContainer = SlateText,
    background = SlateBackground,
    onBackground = SlateText,
    surface = CardSurface,
    onSurface = SlateText,
    surfaceVariant = SoftSurfaceVariant,
    onSurfaceVariant = MutedSlateText,
    outline = BorderOutline,
    error = SeverityRed,
    onError = Color.White,
  )

private val AppShapes =
  Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
  )

@Composable
fun DmDangerTheme(content: @Composable () -> Unit) {
  MaterialTheme(
    colorScheme = ClinicalLightColorScheme,
    shapes = AppShapes,
    typography = Typography,
    content = content,
  )
}
