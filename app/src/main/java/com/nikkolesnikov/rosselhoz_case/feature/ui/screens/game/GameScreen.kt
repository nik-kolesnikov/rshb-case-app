package com.nikkolesnikov.rosselhoz_case.feature.ui.screens.game

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nikkolesnikov.rosselhoz_case.domain.Reward
import kotlinx.coroutines.delay
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun GameScreen(
    onNavigateToPromo: (Reward) -> Unit,
    viewModel: GameViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.navEvent.collect { event ->
            when (event) {
                is GameNavEvent.NavigateToPromo -> onNavigateToPromo(event.reward)
            }
        }
    }

    var screenVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        screenVisible = true
    }
    var gridVisible by remember { mutableStateOf(false) }
    LaunchedEffect(screenVisible) {
        if (screenVisible) {
            delay(200.milliseconds)
            gridVisible = true
        }
    }

    when (val currentState = state) {
        is GameUiState.Active -> {
            LaunchedEffect(currentState.revealedIndex) {
                if (currentState.revealedIndex != null) {
                    delay(900.milliseconds)
                    viewModel.onAnimationFinished()
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 120.dp)
            ) {
                AnimatedVisibility(
                    visible = screenVisible && currentState.revealedIndex == null,
                    enter = fadeIn(tween(400, easing = FastOutSlowInEasing)) +
                            slideInVertically(
                                initialOffsetY = { -it / 3 },
                                animationSpec = tween(400, easing = FastOutSlowInEasing)
                            ),
                    exit = fadeOut(tween(250)) + shrinkVertically(tween(250))
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Выбирай любую корзинку!",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "В каждой из них лежит промокод от партнера.",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = Color.White.copy(alpha = 0.8f),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                BasketGrid(
                    baskets = currentState.baskets,
                    revealedIndex = currentState.revealedIndex,
                    onBasketClick = viewModel::onBasketClick,
                    gridVisible = gridVisible,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

        }

        GameUiState.Loading -> {
            Box(modifier = Modifier.fillMaxSize()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
        }
    }
}