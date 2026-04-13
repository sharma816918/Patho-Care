package com.example.pathocare.ui.navigation

sealed class Routes(val route: String) {
    object Splash : Routes("splash")
    object Login : Routes("login")
    object Register : Routes("register")
    object Main : Routes("main")
    object Home : Routes("home")
    object Cart : Routes("cart")
    object Bookings : Routes("bookings")
    object Profile : Routes("profile")
}