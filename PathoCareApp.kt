package com.example.pathocare.ui.navigation

import android.content.Context
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.pathocare.data.local.UserSessionManager
import com.example.pathocare.ui.screens.BookingsScreen
import com.example.pathocare.ui.screens.CartScreen
import com.example.pathocare.ui.screens.HomeScreen
import com.example.pathocare.ui.screens.LoginScreen
import com.example.pathocare.ui.screens.ProfileScreen
import com.example.pathocare.ui.screens.RegisterScreen
import com.example.pathocare.ui.screens.SplashScreen
import com.example.pathocare.viewmodel.AppViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun PathoCareApp() {
    val rootNavController = rememberNavController()
    val viewModel: AppViewModel = viewModel()
    val context = LocalContext.current
    val sessionManager = remember { UserSessionManager(context) }
    val isLoggedIn by sessionManager.isLoggedIn.collectAsState(initial = false)

    LaunchedEffect(isLoggedIn) {
        if (isLoggedIn) {
            viewModel.setLoggedInUserFromSession()
        }
    }

    NavHost(
        navController = rootNavController,
        startDestination = Routes.Splash.route
    ) {
        composable(Routes.Splash.route) {
            SplashScreen {
                if (isLoggedIn) {
                    rootNavController.navigate(Routes.Main.route) {
                        popUpTo(Routes.Splash.route) { inclusive = true }
                    }
                } else {
                    rootNavController.navigate(Routes.Login.route) {
                        popUpTo(Routes.Splash.route) { inclusive = true }
                    }
                }
            }
        }

        composable(Routes.Login.route) {
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = {
                    CoroutineScope(Dispatchers.IO).launch {
                        sessionManager.saveLoginState(true)
                    }
                    rootNavController.navigate(Routes.Main.route) {
                        popUpTo(Routes.Login.route) { inclusive = true }
                    }
                },
                onRegisterClick = {
                    rootNavController.navigate(Routes.Register.route)
                }
            )
        }

        composable(Routes.Register.route) {
            RegisterScreen(
                viewModel = viewModel,
                onRegisterSuccess = {
                    rootNavController.navigate(Routes.Login.route) {
                        popUpTo(Routes.Register.route) { inclusive = true }
                    }
                },
                onBackToLogin = {
                    rootNavController.popBackStack()
                }
            )
        }

        composable(Routes.Main.route) {
            MainBottomNav(
                viewModel = viewModel,
                onLogout = {
                    CoroutineScope(Dispatchers.IO).launch {
                        sessionManager.clearSession()
                    }
                    rootNavController.navigate(Routes.Login.route) {
                        popUpTo(Routes.Main.route) { inclusive = true }
                    }
                }
            )
        }
    }
}

@Composable
fun MainBottomNav(
    viewModel: AppViewModel,
    onLogout: () -> Unit
) {
    val navController = rememberNavController()

    val items = listOf(
        Triple(Routes.Home.route, "Home", Icons.Default.Home),
        Triple(Routes.Cart.route, "Cart", Icons.Default.ShoppingCart),
        Triple(Routes.Bookings.route, "Bookings", Icons.Default.ReceiptLong),
        Triple(Routes.Profile.route, "Profile", Icons.Default.Person)
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                items.forEach { item ->
                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any { it.route == item.first } == true,
                        onClick = {
                            navController.navigate(item.first) {
                                popUpTo(Routes.Home.route)
                                launchSingleTop = true
                            }
                        },
                        icon = { Icon(item.third, contentDescription = item.second) },
                        label = { Text(item.second) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Routes.Home.route) {
                HomeScreen(viewModel = viewModel)
            }

            composable(Routes.Cart.route) {
                CartScreen(viewModel = viewModel)
            }

            composable(Routes.Bookings.route) {
                BookingsScreen(viewModel = viewModel)
            }

            composable(Routes.Profile.route) {
                ProfileScreen(
                    viewModel = viewModel,
                    onLogout = onLogout
                )
            }
        }
    }
}