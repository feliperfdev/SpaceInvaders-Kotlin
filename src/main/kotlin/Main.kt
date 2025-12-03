import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import composables.SpaceShip
import themes.appColors

@Composable
@Preview
fun App(onCloseRequest: () -> kotlin.Unit) {
    MaterialTheme(colors = appColors) {
        SpaceShip()
    }
}

fun main() = application {
    Window(
        title = "SpaceInvaders",
        resizable = false,
        state = WindowState(position = WindowPosition(Alignment.Center)),
        onCloseRequest = ::exitApplication) {
        App(
            onCloseRequest = ::exitApplication
        )
    }
}
