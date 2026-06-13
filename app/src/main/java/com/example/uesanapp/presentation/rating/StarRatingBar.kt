package com.example.uesanapp.presentation.rating

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@Composable
fun StarRatingBar(
    rating: Int,
    onRatingChanged: (Int) -> Unit,
    modifier: Modifier = Modifier,
    maxStars: Int = 5,
    starSize: Dp = 32.dp,
    clickable: Boolean = true
) {
    val filledColor = Color(0xFFFFA000)
    val emptyColor = Color(0xFFBDBDBD)

    Row(modifier = modifier) {
        for (index in 1..maxStars) {
            val isFilled = index <= rating
            Canvas(
                modifier = Modifier
                    .size(starSize)
                    .then(if (clickable) Modifier.clickable { onRatingChanged(index) } else Modifier)
            ) {
                val starPath = buildStarPath(size.width, size.height)
                if (isFilled) {
                    drawPath(path = starPath, color = filledColor)
                } else {
                    drawPath(
                        path = starPath,
                        color = emptyColor,
                        style = Stroke(width = size.width * 0.08f)
                    )
                }
            }
        }
    }
}

private fun buildStarPath(width: Float, height: Float): Path {
    val path = Path()
    val centerX = width / 2f
    val centerY = height / 2f
    val outerRadius = (min(width, height) / 2f) * 0.92f
    val innerRadius = outerRadius * 0.42f
    val totalPoints = 10

    for (i in 0 until totalPoints) {
        val radius = if (i % 2 == 0) outerRadius else innerRadius
        val angle = -PI / 2 + i * (PI / 5)
        val x = centerX + (radius * cos(angle)).toFloat()
        val y = centerY + (radius * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    return path
}
