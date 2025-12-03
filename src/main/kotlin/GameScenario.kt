import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.*
import androidx.compose.ui.unit.dp
import composables.Paused
import composables.ShipBullet
import composables.SpaceShip

@Composable
fun GameScenario(onCloseRequest: () -> kotlin.Unit) {
    var gamePaused by remember { mutableStateOf(false) }

    var spaceShipX by remember { mutableStateOf(0.dp) }
    var spaceShipY by remember { mutableStateOf(0.dp) }

    var bulletX by remember { mutableStateOf(spaceShipX) }
    var bulletY by remember { mutableStateOf(spaceShipY) }

    var bulletCalled by remember { mutableStateOf(false) }

    val bulletPosition by animateFloatAsState(targetValue = if (bulletCalled) 400f else 0f,
        animationSpec = tween(
            durationMillis = 2000,
            easing = FastOutSlowInEasing
        ),
        finishedListener = { _ ->
            bulletCalled = false
        },
        label = "bullet")

    val bulletColor by animateColorAsState(targetValue = if (bulletPosition > 160f) Color.Yellow else Color.Red,
        animationSpec = tween(
            durationMillis = 300,
            easing = FastOutSlowInEasing
        ),
    )

    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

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
                            spaceShipY -= 10.dp
                            true
                        }
                        false
                    }
                    Key.DirectionDown -> {
                        if (keyEvent.type == KeyEventType.KeyDown && !gamePaused) {
                            spaceShipY += 10.dp
                            true
                        }
                        false
                    }
                    Key.DirectionLeft -> {
                        if (keyEvent.type == KeyEventType.KeyDown && !gamePaused) {
                            spaceShipX -= 10.dp
                            true
                        }
                        false
                    }
                    Key.DirectionRight -> {
                        if (keyEvent.type == KeyEventType.KeyDown && !gamePaused) {
                            spaceShipX += 10.dp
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
                            bulletX = spaceShipX
                            bulletY = spaceShipY
                            true
                        }
                        false
                    }
                    else -> false
                }
            }
    ) {
        SpaceShip(spaceShipX, spaceShipY)
        if (bulletCalled)
            ShipBullet(
                offsetX = bulletX + bulletPosition.dp,
                offsetY = bulletY + 7.dp,
                bulletColor = bulletColor
            )
        if (gamePaused)
            Paused()
    }
}