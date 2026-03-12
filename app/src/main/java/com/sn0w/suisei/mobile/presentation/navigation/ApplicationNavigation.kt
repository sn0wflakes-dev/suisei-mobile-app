package com.sn0w.suisei.mobile.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sn0w.suisei.mobile.presentation.screen.auth.LoginScreen
import com.sn0w.suisei.mobile.presentation.screen.auth.RegisterScreen

@Composable
fun ApplicationNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ApplicationRoutes.LOGIN,
    ) {
        composable(ApplicationRoutes.LOGIN) {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(ApplicationRoutes.REGISTER)
                }
            )
        }

        composable(ApplicationRoutes.REGISTER) {
            RegisterScreen(

            )
        }
    }
}