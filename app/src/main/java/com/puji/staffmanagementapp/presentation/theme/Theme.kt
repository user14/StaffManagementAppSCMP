package com.puji.staffmanagementapp.presentation.theme

import android.app.Activity
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.runtime.Stable

private val LightColorScheme: ColorScheme = lightColorScheme(
    primary = ColorButtonBackground,
    onPrimary = ColorButtonText,
    primaryContainer = ColorButtonBackground,
    onPrimaryContainer = ColorButtonText,
    secondary = ColorButtonBackground,
    onSecondary = ColorButtonText,
    secondaryContainer = ColorShadowTint,
    onSecondaryContainer = ColorPrimaryText,
    tertiary = ColorFocusedBorder,
    onTertiary = ColorButtonText,
    background = ColorBackground,
    onBackground = ColorPrimaryText,
    surface = ColorBackground,
    onSurface = ColorPrimaryText,
    surfaceVariant = ColorShadowTint,
    onSurfaceVariant = ColorSecondaryText,
    outline = ColorInputBorder,
    outlineVariant = ColorInputBorder,
    error = ColorError,
    onError = ColorButtonText,
    errorContainer = ColorError,
    onErrorContainer = ColorButtonText
)

@Stable
data class ExtendedColors(
    val inputBorder: Color,
    val focusedBorder: Color,
    val secondaryText: Color,
    val loadingIndicator: Color,
    val shadow: Color,
    val disabledButtonBackground: Color,
    val disabledButtonText: Color
)

private val LightExtendedColors = ExtendedColors(
    inputBorder = ColorInputBorder,
    focusedBorder = ColorFocusedBorder,
    secondaryText = ColorSecondaryText,
    loadingIndicator = ColorLoadingIndicator,
    shadow = ColorShadowTint,
    disabledButtonBackground = ColorDisabledButtonBackground,
    disabledButtonText = ColorDisabledButtonText
)

private val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

object StaffTheme {
    val extendedColors: ExtendedColors
        @Composable
        get() = LocalExtendedColors.current
}

@Composable
fun StaffManagementTheme(content: @Composable () -> Unit) {
    val context = LocalContext.current
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (context as Activity).window
            window.statusBarColor = ColorBackground.toArgb()
        }
    }

    CompositionLocalProvider(LocalExtendedColors provides LightExtendedColors) {
        MaterialTheme(
            colorScheme = LightColorScheme,
            typography = AppTypography,
            content = content
        )
    }
}
