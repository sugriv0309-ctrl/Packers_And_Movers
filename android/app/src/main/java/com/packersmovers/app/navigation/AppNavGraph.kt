package com.packersmovers.app.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.packersmovers.app.ui.auth.AuthViewModel
import com.packersmovers.app.ui.auth.LoginScreen
import com.packersmovers.app.ui.auth.RegisterScreen
import com.packersmovers.app.ui.auth.SessionCheck
import com.packersmovers.app.ui.customer.BookingDetailScreen
import com.packersmovers.app.ui.customer.CustomerHomeScreen
import com.packersmovers.app.ui.customer.NewBookingScreen
import com.packersmovers.app.ui.mover.MoverHomeScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val sessionCheck by authViewModel.sessionCheck.collectAsState()

    when (val session = sessionCheck) {
        is SessionCheck.Checking -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        else -> {
            val startDestination = when (session) {
                is SessionCheck.LoggedIn -> if (session.role == "mover") Routes.MoverHome.route else Routes.CustomerHome.route
                else -> Routes.Login.route
            }
            NavHost(navController = navController, startDestination = startDestination) {
                authGraph(navController)
                customerGraph(navController)
                moverGraph(navController)
            }
        }
    }
}

private fun androidx.navigation.NavGraphBuilder.authGraph(navController: NavHostController) {
    composable(Routes.Login.route) {
        LoginScreen(
            onLoginSuccess = { role -> navigateAfterAuth(navController, role) },
            onNavigateToRegister = { navController.navigate(Routes.Register.route) }
        )
    }
    composable(Routes.Register.route) {
        RegisterScreen(
            onRegisterSuccess = { role -> navigateAfterAuth(navController, role) },
            onNavigateToLogin = { navController.popBackStack() }
        )
    }
}

private fun navigateAfterAuth(navController: NavHostController, role: String) {
    val destination = if (role == "mover") Routes.MoverHome.route else Routes.CustomerHome.route
    navController.navigate(destination) {
        popUpTo(0) { inclusive = true }
    }
}

private fun androidx.navigation.NavGraphBuilder.customerGraph(navController: NavHostController) {
    composable(Routes.CustomerHome.route) {
        CustomerHomeScreen(
            onNewBooking = { navController.navigate(Routes.NewBooking.route) },
            onOpenBooking = { id -> navController.navigate(Routes.BookingDetail.build(id)) },
            onLogout = { navController.navigate(Routes.Login.route) { popUpTo(0) { inclusive = true } } }
        )
    }
    composable(Routes.NewBooking.route) {
        NewBookingScreen(
            onBookingCreated = { id ->
                navController.navigate(Routes.BookingDetail.build(id)) {
                    popUpTo(Routes.CustomerHome.route)
                }
            },
            onBack = { navController.popBackStack() }
        )
    }
    composable(Routes.BookingDetail.route) {
        BookingDetailScreen(onBack = { navController.popBackStack() })
    }
}

private fun androidx.navigation.NavGraphBuilder.moverGraph(navController: NavHostController) {
    composable(Routes.MoverHome.route) {
        MoverHomeScreen(
            onLogout = { navController.navigate(Routes.Login.route) { popUpTo(0) { inclusive = true } } }
        )
    }
}
