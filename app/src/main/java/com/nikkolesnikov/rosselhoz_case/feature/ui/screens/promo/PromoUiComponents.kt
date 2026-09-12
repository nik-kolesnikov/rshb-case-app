package com.nikkolesnikov.rosselhoz_case.feature.ui.screens.promo

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ScratchCard(
    promoCode: String,
    onRevealed: () -> Unit,
    modifier: Modifier = Modifier
) {
    var revealedEnough by remember { mutableStateOf(false) }
    val scratchPath = remember { Path() }
    var pathVersion by remember { mutableIntStateOf(0) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(140.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {
        // Нижний слой — то, что открывается
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(listOf(Color(0xFF2E7D32), Color(0xFF66BB6A)))
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = promoCode,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        // Верхний слой — стираемый
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
                .pointerInput(Unit) {
                    detectDragGestures { change, _ ->
                        val point = change.position
                        if (scratchPath.isEmpty) {
                            scratchPath.moveTo(point.x, point.y)
                        } else {
                            scratchPath.lineTo(point.x, point.y)
                        }
                        pathVersion++

                        if (pathVersion > 25 && !revealedEnough) {
                            revealedEnough = true
                            onRevealed()
                        }
                    }
                }
        ) {
            drawRect(color = Color(0xFFB0B0B0)) // защитный слой
            drawContext.canvas.nativeCanvas.apply {
                // рисуем "прозрачные полосы" по пути пальца
            }
            drawPath(
                path = scratchPath,
                color = Color.Transparent,
                style = Stroke(width = 60f, cap = StrokeCap.Round, join = StrokeJoin.Round),
                blendMode = BlendMode.Clear
            )
        }
    }
}