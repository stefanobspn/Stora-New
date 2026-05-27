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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import dev.stefano.storanew.ui.components.StoraScreenWrapper
import dev.stefano.storanew.ui.theme.StoraNewTheme

private val checkoutTabs = listOf("Keypad", "Library")

@Composable
fun CheckoutScreen(
    onChargeClicked: (String) -> Unit,
    onCreateItemClicked: () -> Unit,
    viewModel: CheckoutViewModel = hiltViewModel()
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var amountText by remember { mutableStateOf("0") }
    var currentNavigationIndex by remember { mutableIntStateOf(0) }

    val libraryItems by viewModel.libraryItems.collectAsState()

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

    Scaffold(
        bottomBar = {
            StoraBottomBar(
                selectedIndex = currentNavigationIndex,
                onTabSelected = { currentNavigationIndex = it }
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
                        onKeyClick = { key ->
                            when {
                                key == "C" -> amountText = "0"
                                key != "+" -> {
                                    amountText = if (amountText == "0") key
                                    else if (amountText.length < 11) amountText + key
                                    else amountText
                                }
                            }
                        },
                        onChargeClicked = { onChargeClicked(formattedAmount) },
                        modifier = Modifier.weight(1f)
                    )
                } else {
                    LibraryContent(
                        formattedAmount = formattedAmount,
                        products = libraryItems,
                        onCreateItemClicked = onCreateItemClicked,
                        onChargeClicked = { onChargeClicked(formattedAmount) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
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
            onCreateItemClicked = {}
        )
    }
}