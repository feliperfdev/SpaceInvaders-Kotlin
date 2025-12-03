package composables

import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material.Card
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp

@Composable
fun ShipBullet(offsetX: Dp, offsetY: Dp, bulletColor: Color) {

    Card(
        backgroundColor = bulletColor,
        modifier = Modifier
        .size(width = 10.dp, height = 10.dp)
        .offset { IntOffset(offsetX.roundToPx(), offsetY.roundToPx()) }

    ) {

    }
}