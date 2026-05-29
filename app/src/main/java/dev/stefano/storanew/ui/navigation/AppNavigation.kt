package dev.stefano.storanew.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.stefano.storanew.core.util.formatRupiah
import dev.stefano.storanew.ui.auth.AuthViewModel
import dev.stefano.storanew.ui.auth.DeviceSettingsScreen
import dev.stefano.storanew.ui.auth.LoginScreen
import dev.stefano.storanew.ui.auth.PasswordScreen
import dev.stefano.storanew.ui.auth.SignInScreen
import dev.stefano.storanew.ui.auth.SignUpScreen
import dev.stefano.storanew.ui.checkout.CashTenderScreen
import dev.stefano.storanew.ui.checkout.CheckoutScreen
import dev.stefano.storanew.ui.checkout.CheckoutViewModel
import dev.stefano.storanew.ui.checkout.CreateItemScreen
import dev.stefano.storanew.ui.checkout.ItemManagementScreen
import dev.stefano.storanew.ui.checkout.PaymentMethodScreen
import dev.stefano.storanew.ui.checkout.TransactionSuccessScreen
import dev.stefano.storanew.ui.more.MoreScreen
import dev.stefano.storanew.ui.printer.PrinterScreen
import dev.stefano.storanew.ui.transaction.TransactionDetailScreen
import dev.stefano.storanew.ui.transaction.TransactionScreen
import dev.stefano.storanew.ui.transaction.TransactionViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.LOGIN,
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
                onSignInSubmit = { password -> navController.navigate(NavRoutes.DEVICE_SETTINGS) }
            )
        }

        composable(NavRoutes.SIGN_UP) {
            SignUpScreen(
                onNavigateBack = { navController.popBackStack() },
                onSignUpSubmit = { email, password -> navController.navigate(NavRoutes.DEVICE_SETTINGS) }
            )
        }

        composable(NavRoutes.DEVICE_SETTINGS) {
            DeviceSettingsScreen(
                onStartUsingApp = {
                    navController.navigate(NavRoutes.CHECKOUT) {
                        popUpTo(NavRoutes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.CHECKOUT) { backStackEntry ->
            val checkoutViewModel: CheckoutViewModel = hiltViewModel(backStackEntry)
            CheckoutScreen(
                onChargeClicked = { amount ->
                    navController.navigate(NavRoutes.paymentMethodRoute(amount))
                },
                onCreateItemClicked = { navController.navigate(NavRoutes.createItemRoute()) },
                onCategoryClicked = { navController.navigate(NavRoutes.ITEM_MANAGEMENT) },
                onTransactionsTabClicked = {
                    navController.navigate(NavRoutes.TRANSACTIONS) {
                        launchSingleTop = true
                    }
                },
                onMoreTabClicked = {
                    navController.navigate(NavRoutes.MORE) {
                        launchSingleTop = true
                    }
                },
                viewModel = checkoutViewModel
            )
        }

        composable(
            route = NavRoutes.CREATE_ITEM,
            arguments = listOf(
                androidx.navigation.navArgument("itemId") {
                    type = androidx.navigation.NavType.LongType
                    defaultValue = 0L
                }
            )
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getLong("itemId") ?: 0L
            CreateItemScreen(
                itemId = itemId,
                onBackClicked = { navController.popBackStack() },
                onSaveClicked = { navController.popBackStack() }
            )
        }

        composable(NavRoutes.ITEM_MANAGEMENT) {
            ItemManagementScreen(
                onBackClicked = { navController.popBackStack() },
                onEditItemClicked = { itemId ->
                    navController.navigate(NavRoutes.createItemRoute(itemId))
                }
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

            val checkoutEntry = remember(backStackEntry) {
                navController.getBackStackEntry(NavRoutes.CHECKOUT)
            }
            val checkoutViewModel: CheckoutViewModel = hiltViewModel(checkoutEntry)

            CashTenderScreen(
                amountToPay = amountDecoded,
                onBackClicked = { navController.popBackStack() },
                onTenderClicked = { tenderedString ->
                    val payCents = amountDecoded.filter { it.isDigit() }.toLongOrNull() ?: 0L
                    val tenderCents = tenderedString.filter { it.isDigit() }.toLongOrNull() ?: 0L
                    
                    val changeCents = if (tenderCents > payCents) tenderCents - payCents else 0L

                    val changeFormatted = formatRupiah(changeCents)
                    val totalPaidFormatted = formatRupiah(tenderCents)

                    checkoutViewModel.saveTransaction(amountDecoded)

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
                onPrintReceiptClicked = {
                    navController.navigate(NavRoutes.PRINTER)
                },
                onNoReceiptClicked = {
                    checkoutViewModel.clearCart()
                    navController.navigate(NavRoutes.CHECKOUT) {
                        popUpTo(NavRoutes.CHECKOUT) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.TRANSACTIONS) { backStackEntry ->
            val transactionViewModel: TransactionViewModel = hiltViewModel(backStackEntry)
            TransactionScreen(
                onCheckoutTabClicked = {
                    navController.navigate(NavRoutes.CHECKOUT) {
                        popUpTo(NavRoutes.CHECKOUT) { inclusive = false }
                        launchSingleTop = true
                    }
                },
                onMoreTabClicked = {
                    navController.navigate(NavRoutes.MORE) {
                        launchSingleTop = true
                    }
                },
                onTransactionClicked = { transaction ->
                    val formattedDate = SimpleDateFormat("M/d/yy h:mm a", Locale.US).format(Date(transaction.timestamp))
                    navController.navigate(
                        NavRoutes.transactionDetailRoute(
                            amount = transaction.amountFormatted,
                            date = formattedDate,
                            receipt = "#tx-${transaction.id}",
                            description = transaction.description
                        )
                    )
                },
                viewModel = transactionViewModel
            )
        }

        composable(NavRoutes.TRANSACTION_DETAIL) { backStackEntry ->
            val amountEncoded = backStackEntry.arguments?.getString("amount") ?: ""
            val dateEncoded = backStackEntry.arguments?.getString("date") ?: ""
            val receiptEncoded = backStackEntry.arguments?.getString("receipt") ?: ""
            val descEncoded = backStackEntry.arguments?.getString("description") ?: ""

            val amountDecoded = remember(amountEncoded) { NavRoutes.decode(amountEncoded) }
            val dateDecoded = remember(dateEncoded) { NavRoutes.decode(dateEncoded) }
            val receiptDecoded = remember(receiptEncoded) { NavRoutes.decode(receiptEncoded) }
            val descDecoded = remember(descEncoded) { NavRoutes.decode(descEncoded) }

            TransactionDetailScreen(
                totalAmount = amountDecoded,
                transactionDate = dateDecoded,
                receiptNumber = receiptDecoded,
                description = descDecoded,
                onBackClicked = { navController.popBackStack() },
                onPrintReceiptClicked = {
                    navController.navigate(NavRoutes.PRINTER)
                }
            )
        }

        composable(NavRoutes.MORE) { backStackEntry ->
            val authViewModel: AuthViewModel = hiltViewModel(backStackEntry)
            val user by authViewModel.currentUser.collectAsState()

            val displayName = user?.username ?: "Kasir Stora"
            val email = user?.email ?: "kasir@stora.com"

            MoreScreen(
                displayName = displayName,
                email = email,
                onItemsClicked = {
                    navController.navigate(NavRoutes.CHECKOUT) {
                        popUpTo(NavRoutes.CHECKOUT) { inclusive = false }
                        launchSingleTop = true
                    }
                },
                onTransactionsClicked = {
                    navController.navigate(NavRoutes.TRANSACTIONS) {
                        launchSingleTop = true
                    }
                },
                onSignOutClicked = {
                    authViewModel.signOut()
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(NavRoutes.CHECKOUT) { inclusive = true }
                    }
                },
                onCheckoutTabClicked = {
                    navController.navigate(NavRoutes.CHECKOUT) {
                        popUpTo(NavRoutes.CHECKOUT) { inclusive = false }
                        launchSingleTop = true
                    }
                },
                onTransactionsTabClicked = {
                    navController.navigate(NavRoutes.TRANSACTIONS) {
                        launchSingleTop = true
                    }
                },
                onPrinterTabClicked = {
                    navController.navigate(NavRoutes.PRINTER)
                }
            )
        }

        composable(NavRoutes.PRINTER) {
            PrinterScreen(
                onBackClicked = { navController.popBackStack() }
            )
        }
    }
}
