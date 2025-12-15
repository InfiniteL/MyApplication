package com.example.myapplication.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class AppThemeColors(
    val primary: Color,
    val onPrimary: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color
)

val LocalAppThemeColors = staticCompositionLocalOf {
    AppThemeColors(
        primary = Color.White,
        onPrimary = Color.Black,
        background = Color.White,
        onBackground = Color.Black,
        surface = Color.White,
        onSurface = Color.Black
    )
}

enum class AppTheme(val colors: AppThemeColors) {
    System(
        AppThemeColors(
            primary = Purple40,
            onPrimary = Color.White,
            background = Color.White,
            onBackground = Color.Black,
            surface = Color(0xFFF0F0F0),
            onSurface = Color.Black
        )
    ),
    Black(
        AppThemeColors(
            primary = BlackThemePrimary,
            onPrimary = Color.White,
            background = Color.Black,
            onBackground = Color.White,
            surface = BlackThemeSecondary,
            onSurface = Color.White
        )
    ),
    Gray(
        AppThemeColors(
            primary = GrayThemePrimary,
            onPrimary = Color.White,
            background = Color.Gray,
            onBackground = Color.White,
            surface = Color.LightGray,
            onSurface = Color.Black
        )
    ),
    Green(
        AppThemeColors(
            primary = GreenThemePrimary,
            onPrimary = Color.White,
            background = Color(0xFFE8F5E9),
            onBackground = Color.Black,
            surface = Color.White,
            onSurface = Color.Black
        )
    ),
    White(
        AppThemeColors(
            primary = WhiteThemePrimary,
            onPrimary = Color.Black,
            background = Color.White,
            onBackground = Color.Black,
            surface = Color(0xFFF5F5F5),
            onSurface = Color.Black
        )
    ),
    Pink(
        AppThemeColors(
            primary = PinkThemePrimary,
            onPrimary = Color.Black,
            background = Color(0xFFFFF0F5),
            onBackground = Color.Black,
            surface = Color.White,
            onSurface = Color.Black
        )
    ),
    Navy(
        AppThemeColors(
            primary = NavyThemePrimary,
            onPrimary = Color.White,
            background = Color(0xFFE8EAF6),
            onBackground = Color.Black,
            surface = Color.White,
            onSurface = Color.Black
        )
    )
}
