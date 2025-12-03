package composables

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import models.Bullet

@Composable
fun BulletAnimator(bullet: Bullet, onAnimationEnd: (Bullet) -> Unit) {
    val bulletTravelDistance by animateFloatAsState(
        targetValue = if (bullet.isActive) 400f else 20f,
        animationSpec = tween(
            durationMillis = 1000,
            easing = FastOutSlowInEasing
        ),
        label = "bullet_travel_distance",
        finishedListener = { _ ->
            bullet.isActive = false
            onAnimationEnd(bullet)
        }
    )

    val bulletColor by animateColorAsState(
        targetValue = if (bulletTravelDistance > 160f) Color.Yellow else Color.Red,
        animationSpec = tween(durationMillis = 300),
        label = "bullet_color"
    )

    ShipBullet(
        offsetX = bullet.startX + bulletTravelDistance.dp,
        offsetY = bullet.startY + 7.dp,
        bulletColor = bulletColor
    )
}