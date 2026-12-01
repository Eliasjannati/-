package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val GrandmaLightColorScheme = lightColorScheme(
    primary = PersianTurquoise,
    onPrimary = Color.White,
    primaryContainer = PersianTurquoiseLight,
    onPrimaryContainer = PersianTurquoiseDark,
    secondary = SaffronOrange,
    onSecondary = Color.White,
    secondaryContainer = SaffronOrangeLight,
    onSecondaryContainer = SaffronOrangeDark,
    tertiary = PomegranateRed,
    onTertiary = Color.White,
    tertiaryContainer = PomegranateLight,
    onTertiaryContainer = PomegranateRed,
    background = WarmCream,
    onBackground = WalnutBrown,
    surface = SoftParchment,
    onSurface = WalnutBrown,
    surfaceVariant = WarmCreamDark,
    onSurfaceVariant = WarmTaupe,
    outline = SoftOutline
)

private val GrandmaDarkColorScheme = darkColorScheme(
    primary = PersianTurquoise,
    onPrimary = Color.White,
    primaryContainer = PersianTurquoiseDark,
    onPrimaryContainer = PersianTurquoiseLight,
    secondary = SaffronOrange,
    onSecondary = Color.White,
    secondaryContainer = SaffronOrangeDark,
    onSecondaryContainer = SaffronOrangeLight,
    tertiary = PomegranateRed,
    onTertiary = Color.White,
    background = EveningWalnut,
    onBackground = CreamText,
    surface = EveningSurface,
    onSurface = CreamText,
    surfaceVariant = EveningCard,
    onSurfaceVariant = Color(0xFFD7C4B4),
    outline = Color(0xFF5D483E)
)

val GrandmaShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun GrandmasHouseTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) GrandmaDarkColorScheme else GrandmaLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = GrandmaTypography,
        shapes = GrandmaShapes,
        content = content
    )
}
