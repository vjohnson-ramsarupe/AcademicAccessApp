package org.example.academicaccessapp.theme



import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 🎨 Custom Colors
val BluePrimary = Color(0xFF0D47A1)      // Deep blue
val YellowAccent = Color(0xFFFFC107)     // Bright yellow
val LightBlue = Color(0xFFBBDEFB)
val LightYellow = Color(0xFFFFF9C4)
val PUBlue = Color(0xFF0D47A1)

// 🌞 Light Theme
private val LightColors = lightColorScheme(
    primary =PUBlue,
    onPrimary = Color.White,
    secondary = YellowAccent,
    onSecondary = Color.Black,
    background = LightYellow,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(),
        content = content
    )
}