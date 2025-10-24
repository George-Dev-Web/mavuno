package com.jijo01.mavuno.ui.theme.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.jijo01.mavuno.data.AppDataContainer
import com.jijo01.mavuno.ui.theme.ui.screens.auth.RegisterScreen
import com.jijo01.mavuno.ui.theme.ui.screens.auth.SignInScreen
import com.jijo01.mavuno.ui.theme.ui.screens.HomeScreen
import com.jijo01.mavuno.ui.theme.ui.viewmodels.AuthViewModel


@Composable
fun AppNavHost(navController: NavHostController) {
    // ------------------------------
    // 1️⃣ Instantiate AppDataContainer & AuthViewModel
    // ------------------------------
    val context = LocalContext.current
    val appContainer = remember { AppDataContainer(context) }
    val authViewModel = remember { AuthViewModel(appContainer.userRepository) }

    // ------------------------------
    // 2️⃣ Navigation graph
    // ------------------------------
    NavHost(
        navController = navController,
        startDestination = "signin"
    ) {
        composable("signin") {
            SignInScreen(
                navController = navController,
                viewModel = authViewModel
            )
        }

        composable("register") {
            RegisterScreen(
                navController = navController,
                viewModel = authViewModel
            )
        }

        composable("home") {
            HomeScreen(navController = navController)
        }
    }
}




//package com.jijo01.mavuno
//
//
//import androidx.compose.runtime.Composable
//import androidx.navigation.NavHostController
//import androidx.navigation.compose.NavHost
//import androidx.navigation.compose.composable
//import com.jijo01.mavuno.ui.theme.ui.screens.ChamaScreen
//import com.jijo01.mavuno.ui.theme.ui.screens.FarmWalletScreen
//import com.jijo01.mavuno.ui.theme.ui.screens.HomeScreen
//
//@Composable
//fun AppNavHost(navController: NavHostController) {
//    NavHost(navController = navController, startDestination = "home") {
//        composable("home") { HomeScreen(navController) }
//        composable("farm_wallet") { FarmWalletScreen() }
//        composable("chama") { ChamaScreen() }
//    }
//}
