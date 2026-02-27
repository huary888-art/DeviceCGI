package com.huary.ui.theme

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Typography
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun NewTheme(isDark: Boolean = false, content: @Composable () -> Unit) {
    MaterialTheme(content = content, colors = if (isDark) DarkColors else LightColors, typography = JetnewsTypography)
}

private val LightColors = lightColors(
    primary = Cyan500,
    primaryVariant = Cyan900,
    onPrimary = Color.Black,
    secondary = Blue500,
    secondaryVariant = Blue900,
    onSecondary = Color.White,
    error = Red500
)

private val DarkColors = darkColors(
    primary = Blue900,
    primaryVariant = Blue500,
    onPrimary = Color.White,
    secondary = Cyan900,
    secondaryVariant = Cyan500,
    onSecondary = Color.Black,
    error = Red500
)

val JetnewsTypography = Typography(
    h4 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = 30.sp,
    ),
    h5 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = 24.sp
    ),
    h6 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = 20.sp
    ),
    subtitle1 = TextStyle(
        fontWeight = FontWeight.W600,
        fontSize = 16.sp
    ),
    subtitle2 = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize = 14.sp
    ),
    body1 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
    body2 = TextStyle(
        fontSize = 14.sp
    ),
    button = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize = 14.sp
    ),
    caption = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp
    ),
    overline = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize = 12.sp
    )
)


