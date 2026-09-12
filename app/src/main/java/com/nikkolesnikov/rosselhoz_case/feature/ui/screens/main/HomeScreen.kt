package com.nikkolesnikov.rosselhoz_case.feature.ui.screens.main

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nikkolesnikov.rosselhoz_case.R

@Composable
fun HomeScreen(
    onStartClick: () -> Unit
) {
    var startAnim by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        startAnim = true
    }

    val titleAlpha by animateFloatAsState(
        targetValue = if (startAnim) 1f else 0f,
        animationSpec = tween(durationMillis = 500, delayMillis = 120, easing = FastOutSlowInEasing),
        label = "titleAlpha"
    )

    val titleOffsetY by animateDpAsState(
        targetValue = if (startAnim) 0.dp else (-16).dp,
        animationSpec = tween(durationMillis = 500, delayMillis = 120, easing = FastOutSlowInEasing),
        label = "titleOffsetY"
    )

    val semicircleOffsetY by animateDpAsState(
        targetValue = if (startAnim) 0.dp else 260.dp,
        animationSpec = tween(durationMillis = 900, delayMillis = 60, easing = FastOutSlowInEasing),
        label = "semicircleOffsetY"
    )

    val buttonAlpha by animateFloatAsState(
        targetValue = if (startAnim) 1f else 0f,
        animationSpec = tween(durationMillis = 450, delayMillis = 420, easing = FastOutSlowInEasing),
        label = "buttonAlpha"
    )

    val buttonOffsetY by animateDpAsState(
        targetValue = if (startAnim) 0.dp else 20.dp,
        animationSpec = tween(durationMillis = 520, delayMillis = 420, easing = FastOutSlowInEasing),
        label = "buttonOffsetY"
    )

    val backgroundGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF248341),
            Color(0xFFFFCA08)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = 16.dp, bottom = 128.dp)
                .offset(y = titleOffsetY)
                .alpha(titleAlpha)
        ) {
            Image(
                painter = painterResource(R.drawable.rshb_logo_full),
                contentDescription = null,
            )
            Spacer(Modifier.height(32.dp))
            Text(
                text = "Выиграй свой свой промокод!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                color = Color.White,
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Специально для студентов ТПУ Россельхозбанк организовал ярмарку промокодов! \n Скорее забирай свой!",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                color = Color.White.copy(0.8f),
            )
        }


        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(y = semicircleOffsetY)
                .width(440.dp)
                .height(280.dp)
                .background(
                    color = Color(0xFFFFD43A),
                    shape = RoundedCornerShape(topStart = 240.dp, topEnd = 240.dp)
                )
        )

        /* Button(
            onClick = onStartClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1F6E36),
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(18.dp),

        ) {
            Text(
                text = "Начать",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 4.dp)
            )
        }
         */
        Surface(
            onClick = onStartClick,
            shape = RoundedCornerShape(28.dp),
            color = Color(0xFF1F6E36),
            contentColor = Color.White,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 100.dp)
                .offset(y = buttonOffsetY)
                .alpha(buttonAlpha)
        ) {
            Text(
                text = "За призами!",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 30.dp, vertical = 15.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    HomeScreen(onStartClick = {})
}