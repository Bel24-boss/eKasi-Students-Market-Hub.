package com.example.ekasistudentsmarkethub.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object Dashboard : Screen("dashboard")
    object Marketplace : Screen("marketplace")
    object AddProduct : Screen("add_product")
    object RentATool : Screen("rent_a_tool")
    object FreelanceHub : Screen("freelance_hub")
    object Accommodation : Screen("accommodation")
    object AccommodationDetail : Screen("accommodation_detail/{id}") {
        fun createRoute(id: String) = "accommodation_detail/$id"
    }
    object Profile : Screen("profile")
    object Map : Screen("map")
    object ListingDetail : Screen("listing_detail/{id}") {
        fun createRoute(id: String) = "listing_detail/$id"
    }
}
