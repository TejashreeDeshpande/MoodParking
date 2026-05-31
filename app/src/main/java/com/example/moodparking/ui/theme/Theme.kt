package com.example.moodparking.ui.theme


import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowCompat.getInsetsController

private val DarkColors = darkColorScheme(
    primary = Color(0xFF3B82F6),
    secondary = Color(0xFF10B981),
    background = Color(0xFF0F172A),
    surface = Color(0xFF1E293B),
    surfaceVariant = Color(0xFF334155),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White,
    onSurfaceVariant = Color(0xFFCBD5E1)
)

@Composable
fun MoodParkingTheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current

    SideEffect {
        val window = (view.context as Activity).window

        window.navigationBarColor =
            android.graphics.Color.parseColor("#0F172A")

        window.statusBarColor =
            android.graphics.Color.parseColor("#0F172A")

        getInsetsController(
            window,
            view
        ).isAppearanceLightNavigationBars = false

        getInsetsController(
            window,
            view
        ).isAppearanceLightStatusBars = false
    }
    MaterialTheme(
        colorScheme = DarkColors,
        content = content
    )
}