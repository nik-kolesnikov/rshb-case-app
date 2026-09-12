package com.nikkolesnikov.rosselhoz_case.feature.nav

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.nikkolesnikov.rosselhoz_case.feature.ui.screens.game.GameScreen
import com.nikkolesnikov.rosselhoz_case.feature.ui.screens.main.HomeScreen
import com.nikkolesnikov.rosselhoz_case.feature.ui.screens.main.SplashScreen

@Composable
fun RootComposable() {
    val backStack = rememberNavBackStack(Screen.SplashScreen)

    val backgroundGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF248341),
            Color(0xFFFFCA08)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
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
                    HomeScreen {
                        backStack.removeLastOrNull()
                        backStack.add(Screen.GameScreen)
                    }
                }

                entry<Screen.GameScreen> {
                    GameScreen(
                        onNavigateToPromo = { reward -> println(reward.id) }
                    )
                }

                entry<Screen.PromoScreen> {
                    // PromoScreen
                }
            }
        )
    }
}