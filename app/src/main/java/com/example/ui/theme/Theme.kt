package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = CurzonCrimson,
    onPrimary = Color.White,
    primaryContainer = CurzonCrimsonContainer,
    onPrimaryContainer = OnCurzonCrimsonContainer,
    secondary = SenateNavy,
    onSecondary = Color.White,
    secondaryContainer = SenateNavyContainer,
    onSecondaryContainer = OnSenateNavyContainer,
    tertiary = MeritEmerald,
    onTertiary = Color.White,
    tertiaryContainer = MeritEmeraldContainer,
    onTertiaryContainer = OnMeritEmeraldContainer,
    background = OmrPaperIvory,
    onBackground = OmrInkPrimary,
    surface = OmrCardSurface,
    onSurface = OmrInkPrimary,
    surfaceVariant = OmrSurfaceVariant,
    onSurfaceVariant = OmrInkSecondary,
    error = PenaltyRed,
    onError = Color.White,
    errorContainer = PenaltyRedContainer,
    onErrorContainer = Color(0xFF410002)
)

private val DarkColorScheme = darkColorScheme(
    primary = CurzonCrimsonLight,
    onPrimary = Color(0xFF5F0819),
    primaryContainer = CurzonCrimson,
    onPrimaryContainer = Color(0xFFFFD9DC),
    secondary = SenateNavyLight,
    onSecondary = Color(0xFF0E1D3A),
    secondaryContainer = Color(0xFF28395F),
    onSecondaryContainer = Color(0xFFDCE4F9),
    tertiary = MeritEmeraldLight,
    onTertiary = Color(0xFF003824),
    tertiaryContainer = Color(0xFF0E5E42),
    onTertiaryContainer = Color(0xFFD1F5E4),
    background = StudyDeskSlate,
    onBackground = StudyDeskInkPrimary,
    surface = StudyDeskCard,
    onSurface = StudyDeskInkPrimary,
    surfaceVariant = StudyDeskSurfaceVariant,
    onSurfaceVariant = StudyDeskInkSecondary,
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
