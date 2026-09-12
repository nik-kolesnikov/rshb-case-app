package com.nikkolesnikov.rosselhoz_case.feature.nav

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.nikkolesnikov.rosselhoz_case.feature.ui.screens.main.HomeScreen
import com.nikkolesnikov.rosselhoz_case.feature.ui.screens.main.SplashScreen

@Composable
fun RootComposable() {
    val backStack = rememberNavBackStack(Screen.SplashScreen)
    val currentDestination = backStack.lastOrNull()

    Box(
        modifier = Modifier
            .fillMaxSize()
            //TODO: .background()
    ) {
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            entryProvider = entryProvider {
                entry<Screen.SplashScreen> {
                    SplashScreen(
                        onTimeout = {
                            backStack.removeLastOrNull()
                            backStack.add(Screen.HomeScreen)
                        }
                    )
                }

                entry<Screen.HomeScreen> {
                    HomeScreen {}
                }

                entry<Screen.ActionScreen> {
                    // ActionScreen
                }

                entry<Screen.PromoScreen> {
                    // PromoScreen
                }
            }
        )
    }
}