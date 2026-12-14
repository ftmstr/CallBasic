package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val PlusJakartaSansFamily = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

val LexendFamily = FontFamily(
    Font(R.font.lexend, FontWeight.Normal),
    Font(R.font.lexend, FontWeight.Medium),
    Font(R.font.lexend, FontWeight.SemiBold),
    Font(R.font.lexend, FontWeight.Bold)
)

/**
 * Creates a Senior-Mode-scaled Material 3 Typography using bundled local Lexend + Plus Jakarta Sans.
 * Base bodyLarge is 19sp–20sp for effortless legibility (per CallBasic TUR019).
 */
fun callBasicTypography(scaleFactor: Float = 1.0f): Typography {
    fun s(v: Float) = (v * scaleFactor).sp
    return Typography(
        displaySmall = TextStyle(
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.Bold,
            fontSize = s(32f),
            lineHeight = s(40f),
            letterSpacing = (-0.25).sp
        ),
        headlineLarge = TextStyle(
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.Bold,
            fontSize = s(28f),
            lineHeight = s(36f),
            letterSpacing = (-0.2).sp
        ),
        headlineMedium = TextStyle(
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.Bold,
            fontSize = s(24f),
            lineHeight = s(32f)
        ),
        titleLarge = TextStyle(
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = s(22f),
            lineHeight = s(28f)
        ),
        titleMedium = TextStyle(
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = s(19f),
            lineHeight = s(26f)
        ),
        bodyLarge = TextStyle(
            fontFamily = LexendFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(18f),
            lineHeight = s(27f),
            letterSpacing = 0.15.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = LexendFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(16f),
            lineHeight = s(24f),
            letterSpacing = 0.15.sp
        ),
        bodySmall = TextStyle(
            fontFamily = LexendFamily,
            fontWeight = FontWeight.Normal,
            fontSize = s(14f),
            lineHeight = s(20f),
            letterSpacing = 0.2.sp
        ),
        labelLarge = TextStyle(
            fontFamily = PlusJakartaSansFamily,
            fontWeight = FontWeight.Bold,
            fontSize = s(18f),
            lineHeight = s(22f),
            letterSpacing = 0.2.sp
        ),
        labelMedium = TextStyle(
            fontFamily = LexendFamily,
            fontWeight = FontWeight.Medium,
            fontSize = s(14f),
            lineHeight = s(18f),
            letterSpacing = 0.25.sp
        ),
        labelSmall = TextStyle(
            fontFamily = LexendFamily,
            fontWeight = FontWeight.Medium,
            fontSize = s(13f),
            lineHeight = s(16f),
            letterSpacing = 0.3.sp
        )
    )
}
