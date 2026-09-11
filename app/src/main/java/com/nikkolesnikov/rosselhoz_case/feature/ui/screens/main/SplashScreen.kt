package com.nikkolesnikov.rosselhoz_case.feature.ui.screens.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nikkolesnikov.rosselhoz_case.R
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(3000.milliseconds)
        onTimeout()
    }

    val rshbGradient = Brush.linearGradient(colors = listOf(Color(0xFF248341), Color(0xFFFFCA08)))
    Box(modifier = Modifier
        .fillMaxSize()
        .background(rshbGradient),
        contentAlignment = Alignment.Center) {
        Image(
            painter = painterResource(R.drawable.rshb_logo_transparent),
            contentDescription = null,
            modifier = Modifier.size(240.dp)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.align(Alignment.BottomCenter).padding(vertical = 25.dp)
        ) {
            Text(
                text = "Разработано в",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold
            )
            Image(
                painter = painterResource(R.drawable.tpu_logo),
                contentDescription = "Политех лучше всех!",
                modifier = Modifier.size(
                    height = 45.dp,
                    width = 135.dp
                )

            )
        }
    }
}

@Preview
@Composable
private fun Test() {
    SplashScreen {  }
}