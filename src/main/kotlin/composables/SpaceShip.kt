package composables

import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material.Card
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp

@Composable
fun SpaceShip() {
    var offsetX by remember { mutableStateOf(0.dp) }
    var offsetY by remember { mutableStateOf(0.dp) }
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Card(modifier = Modifier
        .size(width = 30.dp, height = 30.dp)
        .offset { IntOffset(offsetX.roundToPx(), offsetY.roundToPx()) }
        .focusRequester(focusRequester)
        .focusable()
        .onKeyEvent { keyEvent: KeyEvent ->
            when (keyEvent.key) {
                Key.DirectionUp -> {
                    offsetY -= 10.dp
                    true // Indicate that the event was handled
                }
                Key.DirectionDown -> {
                    offsetY += 10.dp
                    true
                }
                Key.DirectionLeft -> {
                    offsetX -= 10.dp
                    true
                }
                Key.DirectionRight -> {
                    offsetX += 10.dp
                    true
                }
                else -> {
                    false // Let other handlers process the event
                }
            }
        }
    ) {

    }
}