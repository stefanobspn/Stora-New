package dev.stefano.storanew.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.stefano.storanew.core.util.formatRupiah
import dev.stefano.storanew.ui.auth.DeviceSettingsScreen
import dev.stefano.storanew.ui.auth.LoginScreen
import dev.stefano.storanew.ui.auth.PasswordScreen
import dev.stefano.storanew.ui.auth.SignInScreen
import dev.stefano.storanew.ui.auth.SignUpScreen
import dev.stefano.storanew.ui.checkout.CashTenderScreen
import dev.stefano.storanew.ui.checkout.CheckoutScreen
import dev.stefano.storanew.ui.checkout.CheckoutViewModel
import dev.stefano.storanew.ui.checkout.CreateItemScreen
import dev.stefano.storanew.ui.checkout.PaymentMethodScreen
import dev.stefano.storanew.ui.checkout.TransactionSuccessScreen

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
        composable(NavRoutes.CHECKOUT) { backStackEntry ->
            val checkoutViewModel: CheckoutViewModel = hiltViewModel(backStackEntry)
            CheckoutScreen(
                onChargeClicked = { amount ->
                    navController.navigate(NavRoutes.paymentMethodRoute(amount))
                },
                onCreateItemClicked = { navController.navigate(NavRoutes.CREATE_ITEM) },
                viewModel = checkoutViewModel
            )
        }

        composable(NavRoutes.CREATE_ITEM) {
            CreateItemScreen(
                onBackClicked = { navController.popBackStack() },
                onSaveClicked = { navController.popBackStack() }
            )
        }

        composable(NavRoutes.PAYMENT_METHOD) { backStackEntry ->
            val amountEncoded = backStackEntry.arguments?.getString("amount") ?: ""
            val amountDecoded = remember(amountEncoded) { NavRoutes.decode(amountEncoded) }

            PaymentMethodScreen(
                amountToPay = amountDecoded,
                onBackClicked = { navController.popBackStack() },
                onCashPaymentClicked = {
                    navController.navigate(NavRoutes.cashTenderRoute(amountDecoded))
                }
            )
        }

        composable(NavRoutes.CASH_TENDER) { backStackEntry ->
            val amountEncoded = backStackEntry.arguments?.getString("amount") ?: ""
            val amountDecoded = remember(amountEncoded) { NavRoutes.decode(amountEncoded) }

            CashTenderScreen(
                amountToPay = amountDecoded,
                onBackClicked = { navController.popBackStack() },
                onTenderClicked = { tenderedString ->
                    // Strip non-digit chars to perform clean currency calculations
                    val payCents = amountDecoded.filter { it.isDigit() }.toLongOrNull() ?: 0L
                    val tenderCents = tenderedString.filter { it.isDigit() }.toLongOrNull() ?: 0L
                    
                    val changeCents = if (tenderCents > payCents) tenderCents - payCents else 0L

                    val changeFormatted = formatRupiah(changeCents)
                    val totalPaidFormatted = formatRupiah(tenderCents)

                    navController.navigate(
                        NavRoutes.transactionSuccessRoute(changeFormatted, totalPaidFormatted)
                    )
                }
            )
        }

        composable(NavRoutes.TRANSACTION_SUCCESS) { backStackEntry ->
            val changeEncoded = backStackEntry.arguments?.getString("change") ?: ""
            val totalPaidEncoded = backStackEntry.arguments?.getString("totalPaid") ?: ""

            val changeDecoded = remember(changeEncoded) { NavRoutes.decode(changeEncoded) }
            val totalPaidDecoded = remember(totalPaidEncoded) { NavRoutes.decode(totalPaidEncoded) }

            // Obtain shared CheckoutViewModel scoped to the checkout destination to clear cart
            val checkoutEntry = remember(backStackEntry) {
                navController.getBackStackEntry(NavRoutes.CHECKOUT)
            }
            val checkoutViewModel: CheckoutViewModel = hiltViewModel(checkoutEntry)

            TransactionSuccessScreen(
                changeAmount = changeDecoded,
                totalPaidAmount = totalPaidDecoded,
                onNewSaleClicked = {
                    checkoutViewModel.clearCart()
                    navController.navigate(NavRoutes.CHECKOUT) {
                        popUpTo(NavRoutes.CHECKOUT) { inclusive = true }
                    }
                },
                onPrintReceiptClicked = {},
                onNoReceiptClicked = {
                    checkoutViewModel.clearCart()
                    navController.navigate(NavRoutes.CHECKOUT) {
                        popUpTo(NavRoutes.CHECKOUT) { inclusive = true }
                    }
                }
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
                onContinueClicked = { email -> navController.navigate(NavRoutes.passwordRoute(email)) }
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
