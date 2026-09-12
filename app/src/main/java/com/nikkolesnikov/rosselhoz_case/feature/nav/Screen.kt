package com.nikkolesnikov.rosselhoz_case.feature.nav

import androidx.navigation3.runtime.NavKey
import com.nikkolesnikov.rosselhoz_case.domain.Reward
import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen: NavKey {

    @Serializable
    data object SplashScreen: Screen

    @Serializable
    data object HomeScreen: Screen

    @Serializable
    data object GameScreen: Screen

    @Serializable
    data class PromoScreen(val reward: Reward): Screen
}