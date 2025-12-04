package composables

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import models.Bullet

@Composable
fun BulletAnimator(bullet: Bullet, onAnimationEnd: (Bullet) -> Unit) {

    var targetValueReached by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        targetValueReached = true
    }

    val bulletTravelDistance by animateFloatAsState(
        targetValue = if (targetValueReached) 400f else 0f,
        animationSpec = tween(
            durationMillis = 2000,
            easing = FastOutSlowInEasing
        ),
        label = "bullet_travel_distance",
        finishedListener = { _ ->
            onAnimationEnd(bullet)
        }
    )

    val bulletColor by animateColorAsState(
        targetValue = if (bulletTravelDistance > 160f) Color.Yellow else Color.Red,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
        label = "bullet_color"
    )

    ShipBullet(
        offsetX = bullet.startX + bulletTravelDistance.dp,
        offsetY = bullet.startY + 7.dp,
        bulletColor = bulletColor
    )
}