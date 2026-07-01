package com.example.medicapp.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun MedicAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = PrimaryBlue,
            secondary = SecondaryGreen,
            error = ErrorRed,
            background = BackgroundLight,
            surface = CardBackground
        ),
        typography = Typography(
            titleLarge = TextStyle(
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            ),
            titleMedium = TextStyle(
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp
            ),
            bodyLarge = TextStyle(
                fontSize = 16.sp
            ),
            bodyMedium = TextStyle(
                fontSize = 14.sp
            )
        ),
        content = content
    )
}