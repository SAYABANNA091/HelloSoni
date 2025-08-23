package com.yourdomain.tractorrentalapp.navigation // Adjust package name

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yourdomain.tractorrentalapp.ui.screens.auth.LoginScreen // You'll create this soon
// import com.yourdomain.tractorrentalapp.ui.screens.auth.OtpScreen // And this
// import com.yourdomain.tractorrentalapp.ui.screens.renter.home.RenterHomeScreen // And this

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route // Or Screen.Splash.route
    ) {
        // composable(Screen.Splash.route) { /* SplashScreen() */ }
        composable(Screen.Login.route) {
            LoginScreen(navController = navController) // We'll create LoginScreen next
        }
        // composable(Screen.Otp.route) { backStackEntry ->
        //     val verificationId = backStackEntry.arguments?.getString("verificationId")
        //     if (verificationId != null) {
        //          OtpScreen(navController = navController, verificationId = verificationId)
        //     }
        // }
        // composable(Screen.RenterHome.route) { RenterHomeScreen(navController = navController) }

        // Add other composable routes here as you build them
    }
}
    