package com.jbsoft.scratchcard.presentation.navigation

sealed class Screen(val route: String) {
    data object Main : Screen("main")
    data object Scratch : Screen("scratch")
    data object Activation : Screen("activation/{code}") {
        fun createRoute(code: String) = "activation/$code"
    }
}
