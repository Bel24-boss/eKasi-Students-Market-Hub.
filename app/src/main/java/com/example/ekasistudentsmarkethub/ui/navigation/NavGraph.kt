package com.example.ekasistudentsmarkethub.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.ekasistudentsmarkethub.ui.screens.*

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        modifier = modifier
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController)
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(navController)
        }
        composable(Screen.Map.route) {
            MapScreen(navController)
        }
        composable(Screen.Marketplace.route) {
            MarketplaceScreen(navController)
        }
        composable(Screen.AddProduct.route) {
            AddProductScreen(navController)
        }
        composable(Screen.RentATool.route) {
            RentAToolScreen(navController)
        }
        composable(Screen.FreelanceHub.route) {
            FreelanceHubScreen(navController)
        }
        composable(Screen.Accommodation.route) {
            AccommodationScreen(navController)
        }
        composable(
            route = Screen.AccommodationDetail.route,
            arguments = listOf(navArgument("id") { type = androidx.navigation.NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: ""
            AccommodationDetailScreen(navController, id)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController)
        }
    }
}
