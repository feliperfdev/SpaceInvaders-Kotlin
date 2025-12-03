import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.input.key.*
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application
import composables.Paused
import composables.ShipBullet
import composables.SpaceShip
import themes.appColors

@Composable
@Preview
fun App(onCloseRequest: () -> kotlin.Unit) {
    var gamePaused by remember { mutableStateOf(false) }

    var offsetX by remember { mutableStateOf(0.dp) }
    var offsetY by remember { mutableStateOf(0.dp) }

    var bulletCalled by remember { mutableStateOf(false) }
    val bulletPosition by animateFloatAsState(targetValue = if (bulletCalled) 100f else 0f,
        animationSpec = tween(
            durationMillis = 1000,
            easing = FastOutSlowInEasing
        ),
        finishedListener = { _ ->
            bulletCalled = false
        },
        label = "bullet")

    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    MaterialTheme(
        colors = appColors,
    ) {

        Box(
            modifier = Modifier
                .focusRequester(focusRequester)
                .focusable()
                .onKeyEvent { keyEvent: KeyEvent ->
                when (keyEvent.key) {
                    Key.Escape -> {
                        onCloseRequest()
                        true
                    }
                    Key.DirectionUp -> {
                        if (keyEvent.type == KeyEventType.KeyDown && !gamePaused) {
                            offsetY -= 10.dp
                            true
                        }
                        false
                    }
                    Key.DirectionDown -> {
                        if (keyEvent.type == KeyEventType.KeyDown && !gamePaused) {
                            offsetY += 10.dp
                            true
                        }
                        false
                    }
                    Key.DirectionLeft -> {
                        if (keyEvent.type == KeyEventType.KeyDown && !gamePaused) {
                            offsetX -= 10.dp
                            true
                        }
                        false
                    }
                    Key.DirectionRight -> {
                        if (keyEvent.type == KeyEventType.KeyDown && !gamePaused) {
                            offsetX += 10.dp
                            true
                        }
                        false
                    }
                    Key.Enter -> {
                        if (keyEvent.type == KeyEventType.KeyDown) {
                            gamePaused = !gamePaused
                            true
                        }
                        false
                    }
                    Key.G -> {
                        if (keyEvent.type == KeyEventType.KeyDown && !bulletCalled && !gamePaused) {
                            bulletCalled = true
                            true
                        }
                        false
                    }
                    else -> false
                }
            }
        ) {
            SpaceShip(offsetX, offsetY)
            if (bulletCalled)
                ShipBullet(
                    offsetX = offsetX + bulletPosition.dp,
                    offsetY = offsetY + 7.dp )
            if (gamePaused)
                Paused()
        }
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
