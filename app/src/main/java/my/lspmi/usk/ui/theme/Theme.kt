package my.lspmi.usk.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = MonoDarkPrimary,
    onPrimary = MonoDarkOnPrimary,
    primaryContainer = MonoDarkPrimaryContainer,
    onPrimaryContainer = MonoDarkOnPrimaryContainer,
    secondary = MonoDarkSecondary,
    onSecondary = MonoDarkOnSecondary,
    secondaryContainer = MonoDarkSecondaryContainer,
    onSecondaryContainer = MonoDarkOnSecondaryContainer,
    tertiary = MonoDarkTertiary,
    background = MonoDarkBackground,
    onBackground = MonoDarkOnSurface,
    surface = MonoDarkSurface,
    onSurface = MonoDarkOnSurface,
    surfaceVariant = MonoDarkSurfaceVariant,
    onSurfaceVariant = MonoDarkOnSurfaceVariant,
    outline = MonoDarkOutline,
    error = MonoDarkError,
    errorContainer = MonoDarkErrorContainer,
    onErrorContainer = MonoDarkOnErrorContainer
)

private val LightColorScheme = lightColorScheme(
    primary = MonoLightPrimary,
    onPrimary = MonoLightOnPrimary,
    primaryContainer = MonoLightPrimaryContainer,
    onPrimaryContainer = MonoLightOnPrimaryContainer,
    secondary = MonoLightSecondary,
    onSecondary = MonoLightOnSecondary,
    secondaryContainer = MonoLightSecondaryContainer,
    onSecondaryContainer = MonoLightOnSecondaryContainer,
    tertiary = MonoLightTertiary,
    tertiaryContainer = MonoLightTertiaryContainer,
    background = MonoLightBackground,
    onBackground = MonoLightOnSurface,
    surface = MonoLightSurface,
    onSurface = MonoLightOnSurface,
    surfaceVariant = MonoLightSurfaceVariant,
    onSurfaceVariant = MonoLightOnSurfaceVariant,
    outline = MonoLightOutline,
    error = MonoLightError,
    errorContainer = MonoLightErrorContainer,
    onErrorContainer = MonoLightOnErrorContainer
)

@Composable
fun USKNOV24Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}