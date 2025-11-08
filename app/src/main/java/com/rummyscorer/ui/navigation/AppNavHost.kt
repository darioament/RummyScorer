package com.rummyscorer.ui.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rummyscorer.ui.presentation.GameScreen
import com.rummyscorer.ui.presentation.MainScreen


@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Main.route

    ){
        composable(Screen.Main.route){
            MainScreen(
                onNavigateToGame = {
                    navController.navigate(Screen.Game.route)
                }
            )
        }
        composable(Screen.Game.route){
            GameScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

    }
}