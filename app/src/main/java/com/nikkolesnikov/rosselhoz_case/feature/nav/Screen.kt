package com.nikkolesnikov.rosselhoz_case.feature.nav

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen: NavKey {

    @Serializable
    data object SplashScreen: Screen

    @Serializable
    data object HomeScreen: Screen

    @Serializable
    data object ActionScreen: Screen

    @Serializable
    data object PromoScreen: Screen
}