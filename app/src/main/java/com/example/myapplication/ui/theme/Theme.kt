package com.example.myapplication.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = BlueAccent,
    onPrimary = Color.White,
    primaryContainer = DeepBlue,
    onPrimaryContainer = LightBlue,
    
    secondary = Orange,
    onSecondary = Color.White,
    secondaryContainer = DeepOrange,
    onSecondaryContainer = LightOrange,
    
    tertiary = Purple,
    onTertiary = Color.White,
    tertiaryContainer = DeepPurple,
    onTertiaryContainer = LightPurple,
    
    error = Error,
    onError = Color.White,
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    
    background = Color(0xFF121212),
    onBackground = Color(0xFFE3F2FD),
    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFE3F2FD),
    surfaceVariant = DarkGrey,
    onSurfaceVariant = LightGrey,
    
    outline = MediumGrey,
    outlineVariant = BlueGrey
)

private val LightColorScheme = lightColorScheme(
    primary = DeepBlue,
    onPrimary = Color.White,
    primaryContainer = LightBlue,
    onPrimaryContainer = Color(0xFF001D36),
    
    secondary = Orange,
    onSecondary = Color.White,
    secondaryContainer = LightOrange,
    onSecondaryContainer = Color(0xFF2D1600),
    
    tertiary = Purple,
    onTertiary = Color.White,
    tertiaryContainer = LightPurple,
    onTertiaryContainer = Color(0xFF1D1147),
    
    error = Error,
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    
    background = BackgroundStart,
    onBackground = DarkGrey,
    surface = Color.White,
    onSurface = DarkGrey,
    surfaceVariant = VeryLightGrey,
    onSurfaceVariant = MediumGrey,
    
    outline = BlueGrey,
    outlineVariant = LightGrey
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}