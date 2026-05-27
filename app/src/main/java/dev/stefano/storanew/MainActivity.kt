package dev.stefano.storanew

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.stefano.storanew.ui.auth.DeviceSettingsScreen
import dev.stefano.storanew.ui.auth.LoginScreen
import dev.stefano.storanew.ui.auth.PasswordScreen
import dev.stefano.storanew.ui.auth.SignInScreen
import dev.stefano.storanew.ui.auth.SignUpScreen
import dev.stefano.storanew.ui.checkout.CheckoutScreen
import dev.stefano.storanew.ui.theme.StoraNewTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StoraNewTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "checkout",
        enterTransition = {
            slideInHorizontally(initialOffsetX = { fullWidth -> fullWidth }, animationSpec = tween(300))
        },
        exitTransition = {
            slideOutHorizontally(targetOffsetX = { fullWidth -> -fullWidth }, animationSpec = tween(300))
        },
        popEnterTransition = {
            slideInHorizontally(initialOffsetX = { fullWidth -> -fullWidth }, animationSpec = tween(300))
        },
        popExitTransition = {
            slideOutHorizontally(targetOffsetX = { fullWidth -> fullWidth }, animationSpec = tween(300))
        }
    ) {
        composable("checkout") {
            CheckoutScreen(
                onChargeClicked = { formattedAmount ->
                    println("Stora POS Log: Melakukan Charge Sebesar $formattedAmount")
                }
            )
        }


        composable("login") {
            LoginScreen(
                onNavigateToSignUp = { navController.navigate("signup") },
                onNavigateToSignIn = { navController.navigate("signin") }
            )
        }

        composable("signin") {
            SignInScreen(
                onNavigateBack = { navController.popBackStack() },
                onContinueClicked = { email -> navController.navigate("password/$email") },
                onGoogleSignInClicked = { navController.navigate("device_settings") }
            )
        }

        composable("password/{email}") { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            PasswordScreen(
                emailPassed = email,
                onNavigateBack = { navController.popBackStack() },
                onChangeEmailClicked = { navController.popBackStack() },
                onForgotPasswordClicked = { /* soon */ },
                onSignInSubmit = { _ -> navController.navigate("device_settings") }
            )
        }

        composable("signup") {
            SignUpScreen(
                onNavigateBack = { navController.popBackStack() },
                onSignUpSubmit = { _, _ -> navController.navigate("device_settings") }
            )
        }

        composable("device_settings") {
            DeviceSettingsScreen(
                onStartUsingApp = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
    }
}