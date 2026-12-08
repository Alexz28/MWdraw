package com.taptest.app.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TapTestScreen() {
    var count by rememberSaveable { mutableIntStateOf(0) }

    Surface(modifier = Modifier.fillMaxSize(), color = Background) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(24.dp),
        ) {
            val landscape = maxWidth > maxHeight

            if (landscape) {
                val tapSize = minOf(maxWidth * 0.40f, maxHeight * 0.95f).coerceIn(120.dp, 380.dp)
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly,
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Header()
                        Spacer(Modifier.height(8.dp))
                        Counter(count)
                        Spacer(Modifier.height(16.dp))
                        ResetButton(enabled = count != 0, onClick = { count = 0 })
                    }
                    TapButton(size = tapSize, onTap = { count++ })
                }
            } else {
                val tapSize = minOf(maxWidth * 0.72f, maxHeight * 0.38f).coerceIn(120.dp, 380.dp)
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceEvenly,
                ) {
                    Header()
                    Counter(count)
                    TapButton(size = tapSize, onTap = { count++ })
                    ResetButton(enabled = count != 0, onClick = { count = 0 })
                }
            }
        }
    }
}

@Composable
private fun Header() {
    Text(
        text = "TAP TEST",
        color = TextMuted,
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 6.sp,
    )
}

@Composable
private fun Counter(count: Int) {
    val size = when (count.toString().length) {
        in 1..3 -> 96.sp
        in 4..5 -> 72.sp
        else -> 52.sp
    }
    Text(
        text = count.toString(),
        color = TextPrimary,
        fontSize = size,
        fontWeight = FontWeight.Light,
        textAlign = TextAlign.Center,
        maxLines = 1,
    )
}

@Composable
private fun TapButton(size: Dp, onTap: () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        label = "tapScale",
    )

    Button(
        onClick = onTap,
        interactionSource = interaction,
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = Accent,
            contentColor = OnAccent,
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp, pressedElevation = 0.dp),
        modifier = Modifier
            .size(size)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
    ) {
        Text(
            text = "TAP",
            fontSize = (size.value * 0.2f).sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 4.sp,
        )
    }
}

@Composable
private fun ResetButton(enabled: Boolean, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = CircleShape,
        border = BorderStroke(1.dp, TextMuted),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
        modifier = Modifier
            .width(160.dp)
            .height(48.dp)
            .alpha(if (enabled) 1f else 0.4f),
    ) {
        Text(text = "RESET", letterSpacing = 3.sp, style = MaterialTheme.typography.labelLarge)
    }
}
