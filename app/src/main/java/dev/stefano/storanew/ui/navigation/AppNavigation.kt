package dev.stefano.storanew.ui.navigation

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
import dev.stefano.storanew.ui.checkout.CreateItemScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.CHECKOUT,
        enterTransition = {
            slideInHorizontally(initialOffsetX = { it }, animationSpec = tween(300))
        },
        exitTransition = {
            slideOutHorizontally(targetOffsetX = { -it }, animationSpec = tween(300))
        },
        popEnterTransition = {
            slideInHorizontally(initialOffsetX = { -it }, animationSpec = tween(300))
        },
        popExitTransition = {
            slideOutHorizontally(targetOffsetX = { it }, animationSpec = tween(300))
        }
    ) {
        composable(NavRoutes.CHECKOUT) {
            CheckoutScreen(
                onChargeClicked = {},
                onCreateItemClicked = { navController.navigate(NavRoutes.CREATE_ITEM) }
            )
        }

        composable(NavRoutes.CREATE_ITEM) {
            CreateItemScreen(
                onBackClicked = { navController.popBackStack() },
                onSaveClicked = { navController.popBackStack() }
            )
        }

        composable(NavRoutes.LOGIN) {
            LoginScreen(
                onNavigateToSignUp = { navController.navigate(NavRoutes.SIGN_UP) },
                onNavigateToSignIn = { navController.navigate(NavRoutes.SIGN_IN) }
            )
        }

        composable(NavRoutes.SIGN_IN) {
            SignInScreen(
                onNavigateBack = { navController.popBackStack() },
                onContinueClicked = { email -> navController.navigate(NavRoutes.passwordRoute(email)) },
            )
        }

        composable(NavRoutes.PASSWORD) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            PasswordScreen(
                emailPassed = email,
                onNavigateBack = { navController.popBackStack() },
                onChangeEmailClicked = { navController.popBackStack() },
                onForgotPasswordClicked = {},
                onSignInSubmit = { navController.navigate(NavRoutes.DEVICE_SETTINGS) }
            )
        }

        composable(NavRoutes.SIGN_UP) {
            SignUpScreen(
                onNavigateBack = { navController.popBackStack() },
                onSignUpSubmit = { _, _ -> navController.navigate(NavRoutes.DEVICE_SETTINGS) }
            )
        }

        composable(NavRoutes.DEVICE_SETTINGS) {
            DeviceSettingsScreen(
                onStartUsingApp = {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(NavRoutes.LOGIN) { inclusive = true }
                    }
                }
            )
        }
    }
}
