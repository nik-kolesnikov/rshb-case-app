package com.nikkolesnikov.rosselhoz_case.feature.ui.screens.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nikkolesnikov.rosselhoz_case.domain.Reward
import com.nikkolesnikov.rosselhoz_case.repos.GameRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class GameViewModel(
    private val gameRepository: GameRepository
): ViewModel() {
    private val _state = MutableStateFlow<GameUiState>(GameUiState.Loading)
    val state: StateFlow<GameUiState> = _state.asStateFlow()

    private val _navEvent = Channel<GameNavEvent>(Channel.BUFFERED)
    val navEvent = _navEvent.receiveAsFlow()

    init {
        loadGame()
    }

    private fun loadGame() {
        viewModelScope.launch {
            val game = gameRepository.getGame()
            _state.value = GameUiState.Active(
                baskets = game.rewards.shuffled()
            )
        }
    }

    fun onBasketClick(index: Int) {
        val current = _state.value
        if (current !is GameUiState.Active || current.revealedIndex != null) return

        _state.value = current.copy(
            revealedIndex = index,
            selectedReward = current.baskets[index]
        )
    }

    fun onAnimationFinished() {
        val current = _state.value
        if (current !is GameUiState.Active) return
        val reward = current.selectedReward ?: return

        viewModelScope.launch {
            _navEvent.send(GameNavEvent.NavigateToPromo(reward))
        }
    }

}

sealed interface GameNavEvent {
    data class NavigateToPromo(val reward: Reward): GameNavEvent
}