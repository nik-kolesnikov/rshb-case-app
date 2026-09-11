package com.nikkolesnikov.rosselhoz_case.feature.ui.screens.game

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nikkolesnikov.rosselhoz_case.domain.Reward
import org.koin.compose.viewmodel.koinViewModel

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


}