package com.waenhancer.ui.designsystem

import androidx.compose.runtime.Stable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Stable
data class WaexColors(
    val primary: Color,
    val primaryContainer: Color,
    val onPrimary: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceDim: Color,
    val surfaceContainerLow: Color,
    val surfaceContainer: Color,
    val surfaceContainerHigh: Color,
    val surfaceContainerHighest: Color,
    val onSurfaceVariant: Color,
    val outline: Color,
    val outlineVariant: Color,
    val error: Color,
    val errorContainer: Color,
    val onError: Color,
    val onErrorContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val isLight: Boolean
) {
    val isDark: Boolean get() = !isLight

    val success: Color get() = if (isLight) Color(0xFF1A1A1A) else Color(0xFFE8E8E8)
    val onSuccess: Color get() = if (isLight) Color(0xFFF7F7F5) else Color(0xFF111111)
    val successContainer: Color get() = if (isLight) Color(0xFFE6E6E6) else Color(0xFF2A2A2A)
    val onSuccessContainer: Color get() = if (isLight) Color(0xFF111111) else Color(0xFFF4F4F4)
    val warning: Color get() = if (isLight) Color(0xFF3A3A3A) else Color(0xFFCFCFCF)
    val onWarning: Color get() = if (isLight) Color(0xFFF7F7F5) else Color(0xFF111111)
    val warningContainer: Color get() = if (isLight) Color(0xFFEDEDED) else Color(0xFF333333)
    val onWarningContainer: Color get() = if (isLight) Color(0xFF1A1A1A) else Color(0xFFF4F4F4)
}

/** Paper and ink. No brand color. */
val lightColors = WaexColors(
    primary = Color(0xFF111111),
    primaryContainer = Color(0xFFE8E8E6),
    onPrimary = Color(0xFFF7F7F5),
    background = Color(0xFFF7F7F5),
    onBackground = Color(0xFF111111),
    surface = Color(0xFFFFFDFC),
    onSurface = Color(0xFF111111),
    surfaceDim = Color(0xFFEFEFEA),
    surfaceContainerLow = Color(0xFFF3F3F0),
    surfaceContainer = Color(0xFFEFEFEA),
    surfaceContainerHigh = Color(0xFFE7E7E2),
    surfaceContainerHighest = Color(0xFFDCDCD6),
    onSurfaceVariant = Color(0xFF5C5C58),
    outline = Color(0xFF2B2B2B),
    outlineVariant = Color(0xFFD5D5D0),
    error = Color(0xFF1A1A1A),
    errorContainer = Color(0xFFE4E4E4),
    onError = Color(0xFFF7F7F5),
    onErrorContainer = Color(0xFF111111),
    secondary = Color(0xFF3F3F3C),
    onSecondary = Color(0xFFF7F7F5),
    secondaryContainer = Color(0xFFE8E8E4),
    onSecondaryContainer = Color(0xFF111111),
    isLight = true
)

val darkColors = WaexColors(
    primary = Color(0xFFF4F4F4),
    primaryContainer = Color(0xFF2A2A2A),
    onPrimary = Color(0xFF111111),
    background = Color(0xFF0E0E0E),
    onBackground = Color(0xFFF3F3F3),
    surface = Color(0xFF141414),
    onSurface = Color(0xFFF7F7F7),
    surfaceDim = Color(0xFF0E0E0E),
    surfaceContainerLow = Color(0xFF171717),
    surfaceContainer = Color(0xFF1C1C1C),
    surfaceContainerHigh = Color(0xFF242424),
    surfaceContainerHighest = Color(0xFF2E2E2E),
    onSurfaceVariant = Color(0xFFB5B5B5),
    outline = Color(0xFFE6E6E6),
    outlineVariant = Color(0xFF3A3A3A),
    error = Color(0xFFF2F2F2),
    errorContainer = Color(0xFF2A2A2A),
    onError = Color(0xFF111111),
    onErrorContainer = Color(0xFFF4F4F4),
    secondary = Color(0xFFC8C8C8),
    onSecondary = Color(0xFF111111),
    secondaryContainer = Color(0xFF2A2A2A),
    onSecondaryContainer = Color(0xFFF3F3F3),
    isLight = false
)

val LocalWaexColors = staticCompositionLocalOf { lightColors }
