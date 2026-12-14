package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

enum class CallBasicThemeMode(val labelTr: String) {
    LIGHT("Klasik Açık"),
    DARK("Koyu Gece"),
    HIGH_CONTRAST("Yüksek Kontrast (7:1)")
}

private val LightColorScheme = lightColorScheme(
    primary = TealPrimaryLight,
    onPrimary = TealOnPrimaryLight,
    primaryContainer = TealContainerLight,
    onPrimaryContainer = TealOnContainerLight,
    secondary = AmberSecondaryLight,
    onSecondary = AmberOnSecondaryLight,
    secondaryContainer = AmberContainerLight,
    onSecondaryContainer = AmberOnContainerLight,
    tertiary = SlateTertiaryLight,
    onTertiary = SlateOnTertiaryLight,
    tertiaryContainer = SlateContainerLight,
    onTertiaryContainer = SlateOnContainerLight,
    background = WarmPaperBackground,
    onBackground = InkOnSurface,
    surface = PureCardSurface,
    onSurface = InkOnSurface,
    surfaceVariant = SoftSurfaceVariant,
    onSurfaceVariant = MutedOnSurfaceVariant,
    outline = ClearOutline,
    outlineVariant = SubtleOutlineVariant,
    error = DangerCrimsonLight,
    onError = DangerOnLight,
    errorContainer = DangerContainerLight,
    onErrorContainer = DangerOnContainerLight
)

private val DarkColorScheme = darkColorScheme(
    primary = TealPrimaryDark,
    onPrimary = TealOnPrimaryDark,
    primaryContainer = TealContainerDark,
    onPrimaryContainer = TealOnContainerDark,
    secondary = AmberSecondaryDark,
    onSecondary = AmberOnSecondaryDark,
    secondaryContainer = AmberContainerDark,
    onSecondaryContainer = AmberOnContainerDark,
    tertiary = SlateTertiaryDark,
    onTertiary = SlateOnTertiaryDark,
    tertiaryContainer = SlateContainerDark,
    onTertiaryContainer = SlateOnContainerDark,
    background = NightBackground,
    onBackground = NightOnSurface,
    surface = NightSurface,
    onSurface = NightOnSurface,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightOnSurfaceVariant,
    outline = NightOutline,
    outlineVariant = NightOutlineVariant,
    error = DangerCrimsonDark,
    onError = DangerOnDark,
    errorContainer = DangerContainerDark,
    onErrorContainer = DangerOnContainerDark
)

private val HighContrastColorScheme = lightColorScheme(
    primary = HighContrastPrimary,
    onPrimary = HighContrastOnPrimary,
    primaryContainer = HighContrastPrimaryContainer,
    onPrimaryContainer = HighContrastText,
    secondary = HighContrastAmber,
    onSecondary = HighContrastOnPrimary,
    secondaryContainer = HighContrastAmberContainer,
    onSecondaryContainer = HighContrastText,
    tertiary = HighContrastPrimary,
    onTertiary = HighContrastOnPrimary,
    tertiaryContainer = HighContrastPrimaryContainer,
    onTertiaryContainer = HighContrastText,
    background = HighContrastBackground,
    onBackground = HighContrastText,
    surface = HighContrastSurface,
    onSurface = HighContrastText,
    surfaceVariant = HighContrastSurfaceVariant,
    onSurfaceVariant = HighContrastText,
    outline = HighContrastOutline,
    outlineVariant = HighContrastOutline,
    error = HighContrastDanger,
    onError = HighContrastOnPrimary,
    errorContainer = HighContrastDangerContainer,
    onErrorContainer = HighContrastText
)

private val CallBasicShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun CallBasicTheme(
    themeMode: CallBasicThemeMode = CallBasicThemeMode.LIGHT,
    fontScaleBoost: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val colorScheme = when (themeMode) {
        CallBasicThemeMode.LIGHT -> LightColorScheme
        CallBasicThemeMode.DARK -> DarkColorScheme
        CallBasicThemeMode.HIGH_CONTRAST -> HighContrastColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = callBasicTypography(fontScaleBoost.coerceIn(0.95f, 1.35f)),
        shapes = CallBasicShapes,
        content = content
    )
}
