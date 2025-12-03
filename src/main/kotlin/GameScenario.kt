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
import composables.BulletAnimator
import composables.Paused
import composables.ShipBullet
import composables.SpaceShip
import models.Bullet

@Composable
fun GameScenario(onCloseRequest: () -> kotlin.Unit) {
    var gamePaused by remember { mutableStateOf(false) }

    var spaceShipX by remember { mutableStateOf(0.dp) }
    var spaceShipY by remember { mutableStateOf(0.dp) }

    var activeBullets by remember { mutableStateOf(listOf<Bullet>()) }

    var bulletIsActive by remember { mutableStateOf(false) }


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
                        if (keyEvent.type == KeyEventType.KeyDown && !gamePaused && !bulletIsActive) {
                            val newBullet = Bullet(
                                startX = spaceShipX,
                                startY = spaceShipY,
                            )
                            activeBullets = activeBullets + newBullet.apply { isActive = true }
                            true
                        }
                        false
                    }
                    else -> false
                }
            }
    ) {
        SpaceShip(spaceShipX, spaceShipY)
        activeBullets.forEach { bullet ->
            key(bullet.id) {
                BulletAnimator(bullet) { bulletToRemove ->
                    activeBullets = activeBullets.minus(bulletToRemove)
                }
            }
        }
        if (gamePaused)
            Paused()
    }
}
