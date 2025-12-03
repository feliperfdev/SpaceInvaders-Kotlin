package models
import androidx.compose.ui.unit.Dp
import java.util.UUID

data class Bullet(
    val id: String = UUID.randomUUID().toString(),
    val startX: Dp,
    val startY: Dp,
    var isActive: Boolean = false
)
