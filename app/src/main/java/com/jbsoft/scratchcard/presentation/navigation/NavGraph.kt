package com.jbsoft.scratchcard.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.jbsoft.scratchcard.presentation.activation.ActivationScreen
import com.jbsoft.scratchcard.presentation.home.HomeScreen
import com.jbsoft.scratchcard.presentation.scratch.ScratchScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(Screen.Main.route) {
            HomeScreen(
                onNavigateToScratch = { navController.navigate(Screen.Scratch.route) },
                onNavigateToActivation = { code ->
                    navController.navigate(Screen.Activation.createRoute(code))
                }
            )
        }
        composable(Screen.Scratch.route) {
            ScratchScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Activation.route) { backStackEntry ->
            val code = backStackEntry.arguments?.getString("code") ?: ""
            ActivationScreen(
                code = code,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
