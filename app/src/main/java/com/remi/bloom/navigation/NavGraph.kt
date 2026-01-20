package com.remi.bloom.navigation

import androidx.compose.runtime.Composable

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Camera : Screen("camera")
    object Result : Screen("result")
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = Screen.Login.route) {
        composable(Screen.Login.route) { LoginScreen(navController) }
        composable(Screen.Register.route) { RegisterScreen(navController) }
        composable(Screen.Camera.route) { CameraScreen(navController) }
        composable(Screen.Result.route) { PlantResultScreen(navController) }
    }
}