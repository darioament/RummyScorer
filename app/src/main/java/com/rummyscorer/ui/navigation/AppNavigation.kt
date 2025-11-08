package com.rummyscorer.ui.navigation

// In a new file, e.g., navigation/AppNavigation.kt

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object Game : Screen("game")
}