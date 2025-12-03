package composables

import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material.Card
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp

@Composable
fun SpaceShip(offsetX: Dp, offsetY: Dp) {
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Card(modifier = Modifier
        .size(width = 30.dp, height = 30.dp)
        .offset { IntOffset(offsetX.roundToPx(), offsetY.roundToPx()) }
        .focusRequester(focusRequester)
        .focusable()
    ) {
    }
}