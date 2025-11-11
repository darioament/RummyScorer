package com.rummyscorer.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rummyscorer.ui.presentation.GameScreen
import com.rummyscorer.ui.presentation.GameViewModel
import com.rummyscorer.ui.presentation.MainScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val gameViewModel: GameViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(Screen.Main.route) {
            // 2. Pass the single ViewModel instance to MainScreen.
            MainScreen(
                gameViewModel = gameViewModel,
                onNavigateToGame = {
                    navController.navigate(Screen.Game.route)
                }
            )
        }
        composable(Screen.Game.route) {
            // 3. Pass the exact same ViewModel instance to GameScreen.
            GameScreen(
                gameViewModel = gameViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}