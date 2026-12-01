package com.example.biometricauth.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.biometricauth.view.LoginScreen
import com.example.biometricauth.viewmodel.HomeScreen


@Composable
fun BiometricNav(innerPadding: PaddingValues){
    val navController = rememberNavController()

    NavHost(navController, startDestination = Login){
        composable<Login>{
            LoginScreen(innerPadding, onLoginSuccess = {
                navController.navigate(Home) {
                    popUpTo<Login> { inclusive = true }
                }
            })
        }
        composable<Home>{
            HomeScreen(innerPadding, onLogout = {
                navController.navigate(Login) {
                    popUpTo<Home> { inclusive = true }
                }
            })
        }
    }
}
