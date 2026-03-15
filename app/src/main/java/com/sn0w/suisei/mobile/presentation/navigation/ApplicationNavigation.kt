package com.sn0w.suisei.mobile.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sn0w.suisei.mobile.presentation.screen.auth.login.LoginScreen
import com.sn0w.suisei.mobile.presentation.screen.auth.register.RegisterScreen
import com.sn0w.suisei.mobile.presentation.screen.auth.verify.VerifyScreen
import com.sn0w.suisei.mobile.presentation.screen.home.HomeScreen

@Composable
fun ApplicationNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ApplicationRoutes.LOGIN,
    ) {
        composable(ApplicationRoutes.LOGIN) {
            LoginScreen(
                onNavigateToHome = {
                    navController.navigate(ApplicationRoutes.HOME)
                },
                onNavigateToRegister = {
                    navController.navigate(ApplicationRoutes.REGISTER)
                }
            )
        }

        composable(ApplicationRoutes.REGISTER) {
            RegisterScreen(
                onNavigateToLogin = {
                    navController.navigate(ApplicationRoutes.LOGIN)
                },
                onNavigateToVerify = {
                    navController.navigate(ApplicationRoutes.VERIFY)
                }
            )
        }

        composable ( ApplicationRoutes.HOME ) {
            HomeScreen()
        }

        composable (ApplicationRoutes.VERIFY) {
            VerifyScreen()
        }
    }
}