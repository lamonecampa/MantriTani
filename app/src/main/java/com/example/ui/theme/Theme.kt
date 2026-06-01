package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = ForestDarkPrimary,
    secondary = ForestDarkSecondary,
    tertiary = ForestDarkTertiary,
    background = ForestDarkBg,
    surface = ForestDarkSurface,
    onBackground = ForestDarkOnBackground,
    onSurface = ForestDarkOnSurface
  )

private val LightColorScheme =
  lightColorScheme(
    primary = ForestGreenPrimary,
    secondary = ForestGreenSecondary,
    tertiary = ForestGreenTertiary,
    background = ForestLightBg,
    surface = ForestLightSurface,
    onBackground = ForestLightOnBackground,
    onSurface = ForestLightOnSurface
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Dynamic color is disabled by default to force our premium Forest Green branding
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
