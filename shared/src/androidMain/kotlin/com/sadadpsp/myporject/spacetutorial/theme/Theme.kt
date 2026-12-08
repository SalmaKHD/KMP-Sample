package com.example.compose
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.sadadpsp.myporject.spacetutorial.theme.AppTypography
import com.sadadpsp.myporject.spacetutorial.theme.backgroundDark
import com.sadadpsp.myporject.spacetutorial.theme.backgroundDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.backgroundDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.backgroundLight
import com.sadadpsp.myporject.spacetutorial.theme.backgroundLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.backgroundLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.errorContainerDark
import com.sadadpsp.myporject.spacetutorial.theme.errorContainerDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.errorContainerDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.errorContainerLight
import com.sadadpsp.myporject.spacetutorial.theme.errorContainerLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.errorContainerLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.errorDark
import com.sadadpsp.myporject.spacetutorial.theme.errorDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.errorDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.errorLight
import com.sadadpsp.myporject.spacetutorial.theme.errorLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.errorLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.inverseOnSurfaceDark
import com.sadadpsp.myporject.spacetutorial.theme.inverseOnSurfaceDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.inverseOnSurfaceDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.inverseOnSurfaceLight
import com.sadadpsp.myporject.spacetutorial.theme.inverseOnSurfaceLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.inverseOnSurfaceLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.inversePrimaryDark
import com.sadadpsp.myporject.spacetutorial.theme.inversePrimaryDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.inversePrimaryDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.inversePrimaryLight
import com.sadadpsp.myporject.spacetutorial.theme.inversePrimaryLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.inversePrimaryLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.inverseSurfaceDark
import com.sadadpsp.myporject.spacetutorial.theme.inverseSurfaceDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.inverseSurfaceDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.inverseSurfaceLight
import com.sadadpsp.myporject.spacetutorial.theme.inverseSurfaceLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.inverseSurfaceLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onBackgroundDark
import com.sadadpsp.myporject.spacetutorial.theme.onBackgroundDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onBackgroundDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onBackgroundLight
import com.sadadpsp.myporject.spacetutorial.theme.onBackgroundLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onBackgroundLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onErrorContainerDark
import com.sadadpsp.myporject.spacetutorial.theme.onErrorContainerDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onErrorContainerDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onErrorContainerLight
import com.sadadpsp.myporject.spacetutorial.theme.onErrorContainerLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onErrorContainerLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onErrorDark
import com.sadadpsp.myporject.spacetutorial.theme.onErrorDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onErrorDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onErrorLight
import com.sadadpsp.myporject.spacetutorial.theme.onErrorLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onErrorLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryContainerDark
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryContainerDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryContainerDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryContainerLight
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryContainerLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryContainerLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryDark
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryLight
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onPrimaryLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryContainerDark
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryContainerDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryContainerDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryContainerLight
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryContainerLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryContainerLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryDark
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryLight
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSecondaryLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceDark
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceLight
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceVariantDark
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceVariantDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceVariantDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceVariantLight
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceVariantLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onSurfaceVariantLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryContainerDark
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryContainerDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryContainerDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryContainerLight
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryContainerLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryContainerLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryDark
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryLight
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.onTertiaryLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.outlineDark
import com.sadadpsp.myporject.spacetutorial.theme.outlineDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.outlineDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.outlineLight
import com.sadadpsp.myporject.spacetutorial.theme.outlineLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.outlineLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.outlineVariantDark
import com.sadadpsp.myporject.spacetutorial.theme.outlineVariantDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.outlineVariantDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.outlineVariantLight
import com.sadadpsp.myporject.spacetutorial.theme.outlineVariantLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.outlineVariantLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.primaryContainerDark
import com.sadadpsp.myporject.spacetutorial.theme.primaryContainerDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.primaryContainerDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.primaryContainerLight
import com.sadadpsp.myporject.spacetutorial.theme.primaryContainerLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.primaryContainerLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.primaryDark
import com.sadadpsp.myporject.spacetutorial.theme.primaryDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.primaryDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.primaryLight
import com.sadadpsp.myporject.spacetutorial.theme.primaryLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.primaryLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.scrimDark
import com.sadadpsp.myporject.spacetutorial.theme.scrimDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.scrimDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.scrimLight
import com.sadadpsp.myporject.spacetutorial.theme.scrimLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.scrimLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.secondaryContainerDark
import com.sadadpsp.myporject.spacetutorial.theme.secondaryContainerDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.secondaryContainerDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.secondaryContainerLight
import com.sadadpsp.myporject.spacetutorial.theme.secondaryContainerLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.secondaryContainerLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.secondaryDark
import com.sadadpsp.myporject.spacetutorial.theme.secondaryDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.secondaryDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.secondaryLight
import com.sadadpsp.myporject.spacetutorial.theme.secondaryLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.secondaryLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceBrightDark
import com.sadadpsp.myporject.spacetutorial.theme.surfaceBrightDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceBrightDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceBrightLight
import com.sadadpsp.myporject.spacetutorial.theme.surfaceBrightLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceBrightLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerDark
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighDark
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighLight
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighestDark
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighestDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighestDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighestLight
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighestLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerHighestLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLight
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowDark
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowLight
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowestDark
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowestDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowestDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowestLight
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowestLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceContainerLowestLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceDark
import com.sadadpsp.myporject.spacetutorial.theme.surfaceDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceDimDark
import com.sadadpsp.myporject.spacetutorial.theme.surfaceDimDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceDimDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceDimLight
import com.sadadpsp.myporject.spacetutorial.theme.surfaceDimLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceDimLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceLight
import com.sadadpsp.myporject.spacetutorial.theme.surfaceLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceVariantDark
import com.sadadpsp.myporject.spacetutorial.theme.surfaceVariantDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceVariantDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceVariantLight
import com.sadadpsp.myporject.spacetutorial.theme.surfaceVariantLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.surfaceVariantLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryContainerDark
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryContainerDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryContainerDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryContainerLight
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryContainerLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryContainerLightMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryDark
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryDarkHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryDarkMediumContrast
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryLight
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryLightHighContrast
import com.sadadpsp.myporject.spacetutorial.theme.tertiaryLightMediumContrast

private val lightScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)

private val darkScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)

private val mediumContrastLightColorScheme = lightColorScheme(
    primary = primaryLightMediumContrast,
    onPrimary = onPrimaryLightMediumContrast,
    primaryContainer = primaryContainerLightMediumContrast,
    onPrimaryContainer = onPrimaryContainerLightMediumContrast,
    secondary = secondaryLightMediumContrast,
    onSecondary = onSecondaryLightMediumContrast,
    secondaryContainer = secondaryContainerLightMediumContrast,
    onSecondaryContainer = onSecondaryContainerLightMediumContrast,
    tertiary = tertiaryLightMediumContrast,
    onTertiary = onTertiaryLightMediumContrast,
    tertiaryContainer = tertiaryContainerLightMediumContrast,
    onTertiaryContainer = onTertiaryContainerLightMediumContrast,
    error = errorLightMediumContrast,
    onError = onErrorLightMediumContrast,
    errorContainer = errorContainerLightMediumContrast,
    onErrorContainer = onErrorContainerLightMediumContrast,
    background = backgroundLightMediumContrast,
    onBackground = onBackgroundLightMediumContrast,
    surface = surfaceLightMediumContrast,
    onSurface = onSurfaceLightMediumContrast,
    surfaceVariant = surfaceVariantLightMediumContrast,
    onSurfaceVariant = onSurfaceVariantLightMediumContrast,
    outline = outlineLightMediumContrast,
    outlineVariant = outlineVariantLightMediumContrast,
    scrim = scrimLightMediumContrast,
    inverseSurface = inverseSurfaceLightMediumContrast,
    inverseOnSurface = inverseOnSurfaceLightMediumContrast,
    inversePrimary = inversePrimaryLightMediumContrast,
    surfaceDim = surfaceDimLightMediumContrast,
    surfaceBright = surfaceBrightLightMediumContrast,
    surfaceContainerLowest = surfaceContainerLowestLightMediumContrast,
    surfaceContainerLow = surfaceContainerLowLightMediumContrast,
    surfaceContainer = surfaceContainerLightMediumContrast,
    surfaceContainerHigh = surfaceContainerHighLightMediumContrast,
    surfaceContainerHighest = surfaceContainerHighestLightMediumContrast,
)

private val highContrastLightColorScheme = lightColorScheme(
    primary = primaryLightHighContrast,
    onPrimary = onPrimaryLightHighContrast,
    primaryContainer = primaryContainerLightHighContrast,
    onPrimaryContainer = onPrimaryContainerLightHighContrast,
    secondary = secondaryLightHighContrast,
    onSecondary = onSecondaryLightHighContrast,
    secondaryContainer = secondaryContainerLightHighContrast,
    onSecondaryContainer = onSecondaryContainerLightHighContrast,
    tertiary = tertiaryLightHighContrast,
    onTertiary = onTertiaryLightHighContrast,
    tertiaryContainer = tertiaryContainerLightHighContrast,
    onTertiaryContainer = onTertiaryContainerLightHighContrast,
    error = errorLightHighContrast,
    onError = onErrorLightHighContrast,
    errorContainer = errorContainerLightHighContrast,
    onErrorContainer = onErrorContainerLightHighContrast,
    background = backgroundLightHighContrast,
    onBackground = onBackgroundLightHighContrast,
    surface = surfaceLightHighContrast,
    onSurface = onSurfaceLightHighContrast,
    surfaceVariant = surfaceVariantLightHighContrast,
    onSurfaceVariant = onSurfaceVariantLightHighContrast,
    outline = outlineLightHighContrast,
    outlineVariant = outlineVariantLightHighContrast,
    scrim = scrimLightHighContrast,
    inverseSurface = inverseSurfaceLightHighContrast,
    inverseOnSurface = inverseOnSurfaceLightHighContrast,
    inversePrimary = inversePrimaryLightHighContrast,
    surfaceDim = surfaceDimLightHighContrast,
    surfaceBright = surfaceBrightLightHighContrast,
    surfaceContainerLowest = surfaceContainerLowestLightHighContrast,
    surfaceContainerLow = surfaceContainerLowLightHighContrast,
    surfaceContainer = surfaceContainerLightHighContrast,
    surfaceContainerHigh = surfaceContainerHighLightHighContrast,
    surfaceContainerHighest = surfaceContainerHighestLightHighContrast,
)

private val mediumContrastDarkColorScheme = darkColorScheme(
    primary = primaryDarkMediumContrast,
    onPrimary = onPrimaryDarkMediumContrast,
    primaryContainer = primaryContainerDarkMediumContrast,
    onPrimaryContainer = onPrimaryContainerDarkMediumContrast,
    secondary = secondaryDarkMediumContrast,
    onSecondary = onSecondaryDarkMediumContrast,
    secondaryContainer = secondaryContainerDarkMediumContrast,
    onSecondaryContainer = onSecondaryContainerDarkMediumContrast,
    tertiary = tertiaryDarkMediumContrast,
    onTertiary = onTertiaryDarkMediumContrast,
    tertiaryContainer = tertiaryContainerDarkMediumContrast,
    onTertiaryContainer = onTertiaryContainerDarkMediumContrast,
    error = errorDarkMediumContrast,
    onError = onErrorDarkMediumContrast,
    errorContainer = errorContainerDarkMediumContrast,
    onErrorContainer = onErrorContainerDarkMediumContrast,
    background = backgroundDarkMediumContrast,
    onBackground = onBackgroundDarkMediumContrast,
    surface = surfaceDarkMediumContrast,
    onSurface = onSurfaceDarkMediumContrast,
    surfaceVariant = surfaceVariantDarkMediumContrast,
    onSurfaceVariant = onSurfaceVariantDarkMediumContrast,
    outline = outlineDarkMediumContrast,
    outlineVariant = outlineVariantDarkMediumContrast,
    scrim = scrimDarkMediumContrast,
    inverseSurface = inverseSurfaceDarkMediumContrast,
    inverseOnSurface = inverseOnSurfaceDarkMediumContrast,
    inversePrimary = inversePrimaryDarkMediumContrast,
    surfaceDim = surfaceDimDarkMediumContrast,
    surfaceBright = surfaceBrightDarkMediumContrast,
    surfaceContainerLowest = surfaceContainerLowestDarkMediumContrast,
    surfaceContainerLow = surfaceContainerLowDarkMediumContrast,
    surfaceContainer = surfaceContainerDarkMediumContrast,
    surfaceContainerHigh = surfaceContainerHighDarkMediumContrast,
    surfaceContainerHighest = surfaceContainerHighestDarkMediumContrast,
)

private val highContrastDarkColorScheme = darkColorScheme(
    primary = primaryDarkHighContrast,
    onPrimary = onPrimaryDarkHighContrast,
    primaryContainer = primaryContainerDarkHighContrast,
    onPrimaryContainer = onPrimaryContainerDarkHighContrast,
    secondary = secondaryDarkHighContrast,
    onSecondary = onSecondaryDarkHighContrast,
    secondaryContainer = secondaryContainerDarkHighContrast,
    onSecondaryContainer = onSecondaryContainerDarkHighContrast,
    tertiary = tertiaryDarkHighContrast,
    onTertiary = onTertiaryDarkHighContrast,
    tertiaryContainer = tertiaryContainerDarkHighContrast,
    onTertiaryContainer = onTertiaryContainerDarkHighContrast,
    error = errorDarkHighContrast,
    onError = onErrorDarkHighContrast,
    errorContainer = errorContainerDarkHighContrast,
    onErrorContainer = onErrorContainerDarkHighContrast,
    background = backgroundDarkHighContrast,
    onBackground = onBackgroundDarkHighContrast,
    surface = surfaceDarkHighContrast,
    onSurface = onSurfaceDarkHighContrast,
    surfaceVariant = surfaceVariantDarkHighContrast,
    onSurfaceVariant = onSurfaceVariantDarkHighContrast,
    outline = outlineDarkHighContrast,
    outlineVariant = outlineVariantDarkHighContrast,
    scrim = scrimDarkHighContrast,
    inverseSurface = inverseSurfaceDarkHighContrast,
    inverseOnSurface = inverseOnSurfaceDarkHighContrast,
    inversePrimary = inversePrimaryDarkHighContrast,
    surfaceDim = surfaceDimDarkHighContrast,
    surfaceBright = surfaceBrightDarkHighContrast,
    surfaceContainerLowest = surfaceContainerLowestDarkHighContrast,
    surfaceContainerLow = surfaceContainerLowDarkHighContrast,
    surfaceContainer = surfaceContainerDarkHighContrast,
    surfaceContainerHigh = surfaceContainerHighDarkHighContrast,
    surfaceContainerHighest = surfaceContainerHighestDarkHighContrast,
)

@Immutable
data class ColorFamily(
    val color: Color,
    val onColor: Color,
    val colorContainer: Color,
    val onColorContainer: Color
)

val unspecified_scheme = ColorFamily(
    Color.Unspecified, Color.Unspecified, Color.Unspecified, Color.Unspecified
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable() () -> Unit
) {
  val colorScheme = when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
          val context = LocalContext.current
          if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }
      
      darkTheme -> darkScheme
      else -> lightScheme
  }

  MaterialTheme(
    colorScheme = colorScheme,
    typography = AppTypography,
    content = content
  )
}

