package com.example.biometricauth.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.biometricauth.view.HomeScreen
import com.example.biometricauth.view.LoginScreen
import com.example.biometricauth.viewmodel.LoginViewModel

@Composable
fun BiometricNav(innerPadding: PaddingValues) {
    val navController = rememberNavController()
    val viewModel: LoginViewModel = viewModel()

    NavHost(navController, startDestination = Login) {
        composable<Login> {
            LoginScreen(
                innerPadding = innerPadding,
                viewModel = viewModel,
                onLoginSuccess = {
                    navController.navigate(Home) {
                        popUpTo<Login> { inclusive = true }
                    }
                }
            )
        }
        composable<Home> {
            HomeScreen(
                innerPadding = innerPadding,
                viewModel = viewModel,
                onLogout = {
                    navController.navigate(Login) {
                        popUpTo<Home> { inclusive = true }
                    }
                }
            )
        }
    }
}
