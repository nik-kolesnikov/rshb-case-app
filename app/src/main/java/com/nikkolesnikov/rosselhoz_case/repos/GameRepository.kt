package com.nikkolesnikov.rosselhoz_case.repos

import com.nikkolesnikov.rosselhoz_case.domain.Game

interface GameRepository {
    suspend fun getGame(): Game
}