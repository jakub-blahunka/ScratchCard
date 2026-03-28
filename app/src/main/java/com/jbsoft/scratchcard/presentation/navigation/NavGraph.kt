package com.jbsoft.scratchcard.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(Screen.Main.route) {

        }
        composable(Screen.Scratch.route) {

        }
        composable(Screen.Activation.route) {
            
        }
    }
}
