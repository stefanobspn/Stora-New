package dev.stefano.storanew.ui.checkout

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import dev.stefano.storanew.core.util.formatRupiah
import dev.stefano.storanew.ui.components.StoraBottomBar
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.components.StoraScreenWrapper
import dev.stefano.storanew.ui.components.StoraTextField
import dev.stefano.storanew.ui.theme.StoraNewTheme

private val checkoutTabs = listOf("Keypad", "Library")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    onChargeClicked: (String) -> Unit,
    onCreateItemClicked: () -> Unit,
    onCategoryClicked: () -> Unit,
    onTransactionsTabClicked: () -> Unit,
    onMoreTabClicked: () -> Unit,
    viewModel: CheckoutViewModel = hiltViewModel()
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var amountText by remember { mutableStateOf("0") }
    var showSaleDrawer by remember { mutableStateOf(false) }

    var showNoteDialog by remember { mutableStateOf(false) }
    var tempNoteText by remember { mutableStateOf("") }

    val libraryItems by viewModel.libraryItems.collectAsState()
    val cartItems by viewModel.cartItems.collectAsState()
    val transactionNote by viewModel.transactionNote.collectAsState()

    val totalQuantity = cartItems.sumOf { it.quantity }
    val totalAmountInCents = cartItems.sumOf { it.priceInCents * it.quantity }

    val formattedAmount = remember(amountText) {
        val parsed = amountText.toLongOrNull() ?: 0L
        formatRupiah(parsed)
    }

    val displayFontSize = remember(amountText) {
        when {
            amountText.length <= 4 -> 56.sp
            amountText.length <= 6 -> 50.sp
            amountText.length <= 8 -> 40.sp
            else -> 32.sp
        }
    }

    val currentTypedVal = amountText.toLongOrNull() ?: 0L
    val totalCombinedCents = totalAmountInCents + currentTypedVal

    val showReviewButton = totalQuantity > 1 || (totalQuantity == 1 && amountText != "0")
    val chargeButtonText = when {
        showReviewButton -> "Review Sale (${totalQuantity + if (amountText != "0") 1 else 0})"
        totalQuantity == 1 -> "Charge ${formatRupiah(totalAmountInCents)}"
        amountText != "0" -> "Charge $formattedAmount"
        else -> "Charge Rp0,00"
    }

    val isChargeButtonEnabled = totalQuantity > 0 || amountText != "0"

    val onButtonSubmit = {
        if (showReviewButton) {
            if (amountText != "0") {
                viewModel.addCustomAmount(amountText)
                amountText = "0"
            }
            showSaleDrawer = true
        } else {
            val finalAmount = if (totalQuantity == 1) {
                formatRupiah(totalAmountInCents)
            } else {
                formattedAmount
            }
            onChargeClicked(finalAmount)
        }
    }

    Scaffold(
        bottomBar = {
            StoraBottomBar(
                selectedIndex = 0,
                onTabSelected = { index ->
                    when (index) {
                        1 -> onTransactionsTabClicked()
                        2 -> onMoreTabClicked()
                    }
                }
            )
        }
    ) { innerPadding ->
        StoraScreenWrapper(
            modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                CheckoutTabRow(
                    tabs = checkoutTabs,
                    selectedTab = selectedTab,
                    onTabSelected = { selectedTab = it }
                )

                Spacer(modifier = Modifier.height(16.dp))

                if (selectedTab == 0) {
                    KeypadContent(
                        formattedAmount = formattedAmount,
                        displayFontSize = displayFontSize,
                        amountText = amountText,
                        chargeButtonText = chargeButtonText,
                        isChargeButtonEnabled = isChargeButtonEnabled,
                        noteText = transactionNote,
                        onKeyClick = { key ->
                            when {
                                key == "C" -> amountText = "0"
                                key == "+" -> {
                                    if (amountText != "0") {
                                        viewModel.addCustomAmount(amountText)
                                        amountText = "0"
                                    }
                                }
                                else -> {
                                    amountText = if (amountText == "0") key
                                    else if (amountText.length < 11) amountText + key
                                    else amountText
                                }
                            }
                        },
                        onChargeClicked = onButtonSubmit,
                        onNoteClick = {
                            tempNoteText = transactionNote
                            showNoteDialog = true
                        },
                        modifier = Modifier.weight(1f)
                    )
                } else {
                    LibraryContent(
                        formattedAmount = formattedAmount,
                        products = libraryItems,
                        chargeButtonText = chargeButtonText,
                        isChargeButtonEnabled = isChargeButtonEnabled,
                        onCreateItemClicked = onCreateItemClicked,
                        onCategoryClicked = onCategoryClicked,
                        onProductClicked = { product ->
                            viewModel.addProductToCart(product)
                        },
                        onChargeClicked = onButtonSubmit,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }

    if (showNoteDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showNoteDialog = false },
            title = {
                Text(
                    text = "Add Transaction Note",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            },
            text = {
                Column {
                    Text(
                        text = "This note will be saved in your transaction history details.",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    StoraTextField(
                        value = tempNoteText,
                        onValueChange = { tempNoteText = it },
                        placeholderText = "Enter custom note here...",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                StoraButton(
                    onClick = {
                        viewModel.setTransactionNote(tempNoteText)
                        showNoteDialog = false
                    },
                    modifier = Modifier.width(100.dp),
                    height = 40.dp
                ) {
                    Text(text = "Save", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                androidx.compose.material3.TextButton(
                    onClick = { showNoteDialog = false }
                ) {
                    Text(
                        text = "Cancel",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                }
            },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(16.dp)
        )
    }

    if (showSaleDrawer) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showSaleDrawer = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            CurrentSaleDrawer(
                cartItems = cartItems,
                totalAmountFormatted = formatRupiah(totalAmountInCents),
                onDismissRequest = { showSaleDrawer = false },
                onChargeClicked = {
                    showSaleDrawer = false
                    onChargeClicked(formatRupiah(totalAmountInCents))
                }
            )
        }
    }
}

@Composable
private fun CheckoutTabRow(
    tabs: List<String>,
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            tabs.forEachIndexed { index, title ->
                val isSelected = selectedTab == index
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(4.dp)
                        .background(
                            color = if (isSelected) MaterialTheme.colorScheme.surface else Color.Transparent,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onTabSelected(index) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = title,
                        fontSize = 16.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) MaterialTheme.colorScheme.onBackground
                        else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }
}

@Preview(name = "Checkout Screen - Keypad")
@Composable
fun CheckoutScreenKeypadPreview() {
    StoraNewTheme(darkTheme = false) {
        CheckoutScreen(
            onChargeClicked = {},
            onCreateItemClicked = {},
            onCategoryClicked = {},
            onTransactionsTabClicked = {},
            onMoreTabClicked = {}
        )
    }
}