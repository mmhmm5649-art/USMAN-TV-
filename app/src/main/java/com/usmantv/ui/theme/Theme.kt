package com.usmantv.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.darkColorScheme

object UsmanColors {
    val Amoled = Color(0xFF000000)
    val Surface = Color(0xFF0F0A18)
    val Violet = Color(0xFF8B5CF6)
    val VioletDeep = Color(0xFF6D28D9)
    val VioletGlow = Color(0xFFC4B5FD)
    val TextPrimary = Color(0xFFF5F3FF)
    val TextSecondary = Color(0xFFA8A0BD)
}

@Composable
fun UsmanTvTheme(content: @Composable () -> Unit) {
    // The app is always dark (AMOLED black), regardless of system setting.
    @Suppress("UNUSED_VARIABLE") val ignored = isSystemInDarkTheme()
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = UsmanColors.Violet,
            onPrimary = Color.White,
            background = UsmanColors.Amoled,
            surface = UsmanColors.Surface,
            onSurface = UsmanColors.TextPrimary,
            onBackground = UsmanColors.TextPrimary
        ),
        content = content
    )
}
