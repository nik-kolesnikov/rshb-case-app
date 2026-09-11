package com.nikkolesnikov.rosselhoz_case.feature.ui.screens.game

import com.nikkolesnikov.rosselhoz_case.domain.Reward

sealed interface GameUiState {
    data object Loading: GameUiState
    data class Active(
        val baskets: List<Reward>,
        val revealedIndex: Int? = null,
        val selectedReward: Reward? = null
    ): GameUiState
    // data object Error - пока не нужен, у нас мок репозиторий
}