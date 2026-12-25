package com.example.a193251_drnorizal_lab1.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val CerdikLightColorScheme = lightColorScheme(
    primary = Purple40,
    onPrimary = CerdikWhite,
    secondary = PurpleGrey40,
    onSecondary = CerdikWhite,
    tertiary = Pink40,
    onTertiary = CerdikWhite,
    background = CerdikBackground,
    onBackground = CerdikDark,
    surface = CerdikWhite,
    onSurface = CerdikDark
)

private val CerdikDarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

@Composable
fun CerdikTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        CerdikDarkColorScheme
    } else {
        CerdikLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}