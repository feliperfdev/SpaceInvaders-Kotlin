package themes

import androidx.compose.material.Colors
import androidx.compose.ui.graphics.Color
import org.jetbrains.skia.Color as skiaColor

var appColors = Colors(
    primary = Color(skiaColor.BLUE),
    surface = Color(skiaColor.BLACK),
    onSurface = Color(skiaColor.BLACK),
    secondary = Color(skiaColor.WHITE),
    onSecondary = Color(skiaColor.WHITE),
    onPrimary = Color(skiaColor.BLUE),
    onError = Color(skiaColor.RED),
    error = Color(skiaColor.RED),
    onBackground = Color(skiaColor.BLACK),
    background = Color(skiaColor.BLACK),
    primaryVariant = Color(skiaColor.CYAN),
    secondaryVariant = Color(skiaColor.GREEN),
    isLight = true,
)