package com.nikkolesnikov.rosselhoz_case

import com.nikkolesnikov.rosselhoz_case.data.MockGameRepositoryImpl
import com.nikkolesnikov.rosselhoz_case.feature.ui.screens.game.GameViewModel
import com.nikkolesnikov.rosselhoz_case.repos.GameRepository
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val rshbCaseModule = module {
    single<GameRepository> { MockGameRepositoryImpl() }
    viewModelOf(::GameViewModel)
}