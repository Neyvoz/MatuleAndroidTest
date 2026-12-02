package com.sparko.uikit.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Immutable
data class AppColors(
    val primary: Color,
    val primaryLight: Color,
    val dark: Color,
    val stroke: Color,
    val placeholder: Color,
)

@Immutable
data class AppTypography(
    val title1ExtraBold: TextStyle,
    val title1Semibold: TextStyle,
    val title2Regular: TextStyle,
    val title3Medium: TextStyle,
    val captionRegular: TextStyle,
)

val LocalAppColors = staticCompositionLocalOf<AppColors> {
    error("AppColors не передан, оберни экран в AppTheme")
}

val LocalAppTypography = staticCompositionLocalOf<AppTypography> {
    error("AppTypography не передан, оберни экран в AppTheme")
}

object AppTheme {
    val colors: AppColors
        @Composable
        get() = LocalAppColors.current

    val typography: AppTypography
        @Composable
        get() = LocalAppTypography.current
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val colors = AppColors(
        primary = Primary,
        primaryLight = PrimaryLight,
        dark = Dark,
        stroke = Stroke,
        placeholder = Placeholder,
    )

    val typography = AppTypography(
        title1ExtraBold = TextStyle(
            fontWeight = FontWeight.ExtraBold,
            fontSize = 24.sp,
            lineHeight = 28.sp,
        ),
        title1Semibold = TextStyle(
            fontWeight = FontWeight.SemiBold,
            fontSize = 24.sp,
            lineHeight = 28.sp,
        ),
        title2Regular = TextStyle(
            fontWeight = FontWeight.Normal,
            fontSize = 20.sp,
            lineHeight = 28.sp,
        ),
        title3Medium = TextStyle(
            fontWeight = FontWeight.Medium,
            fontSize = 17.sp,
            lineHeight = 24.sp,
        ),
        captionRegular = TextStyle(
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            lineHeight = 16.sp
        )
    )

    CompositionLocalProvider(
        LocalAppColors provides colors,
        LocalAppTypography provides typography,
    ) {
        content()
    }
}