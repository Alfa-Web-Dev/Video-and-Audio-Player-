package dev.anilbeesetti.nextplayer.core.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** A soft Material "cookie" blob that turns slowly. Used behind artwork and illustrations. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SpinningBlob(size: Dp, color: Color, modifier: Modifier = Modifier, seconds: Int = 24) {
    val turn = rememberInfiniteTransition(label = "blob")
    val angle by turn.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(seconds * 1000, easing = LinearEasing)),
        label = "blob_angle",
    )
    val shape = MaterialShapes.Cookie9Sided.toShape()
    Box(
        modifier = modifier
            .size(size)
            .graphicsLayer {
                rotationZ = angle
                this.shape = shape
                clip = true
            }
            .then(Modifier.background(color)),
    )
}

/** Three little bars that dance, the classic "now playing" glyph. */
@Composable
fun PlayingBars(modifier: Modifier = Modifier, color: Color = MaterialTheme.colorScheme.primary) {
    val t = rememberInfiniteTransition(label = "bars")
    val heights = listOf(420, 560, 340).mapIndexed { i, ms ->
        t.animateFloat(
            initialValue = 0.25f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(tween(ms), RepeatMode.Reverse, initialStartOffset = androidx.compose.animation.core.StartOffset(i * 120)),
            label = "bar$i",
        )
    }
    Canvas(modifier.size(18.dp)) {
        val w = size.width / 5f
        heights.forEachIndexed { i, h ->
            val bh = size.height * h.value
            drawRoundRect(
                color = color,
                topLeft = Offset(i * 2 * w, size.height - bh),
                size = Size(w, bh),
                cornerRadius = CornerRadius(w / 2),
            )
        }
    }
}

/** Seek bar with a wave that moves while playing and flattens when paused. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun WavySeekBar(
    value: Float,
    max: Float,
    playing: Boolean,
    onValueChange: (Float) -> Unit,
    onValueChangeFinished: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        LinearWavyProgressIndicator(
            progress = { if (max > 0f) (value / max).coerceIn(0f, 1f) else 0f },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp),
            amplitude = { if (playing) 1f else 0f },
        )
        Slider(
            value = value.coerceIn(0f, max.coerceAtLeast(1f)),
            onValueChange = onValueChange,
            onValueChangeFinished = onValueChangeFinished,
            valueRange = 0f..max.coerceAtLeast(1f),
            colors = SliderDefaults.colors(
                activeTrackColor = Color.Transparent,
                inactiveTrackColor = Color.Transparent,
                activeTickColor = Color.Transparent,
                inactiveTickColor = Color.Transparent,
            ),
        )
    }
}
