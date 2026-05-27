package dev.stefano.storanew.ui.checkout

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.ui.components.StoraBottomBar
import dev.stefano.storanew.ui.components.StoraScreenWrapper
import dev.stefano.storanew.ui.theme.StoraNewTheme
import java.util.Locale

@Composable
fun CheckoutScreen(
    onChargeClicked: (String) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var amountText by remember { mutableStateOf("0") }
    var currentNavigationIndex by remember { mutableIntStateOf(0) }

    val formattedAmount = remember(amountText) {
        if (amountText == "0" || amountText.isEmpty()) "Rp0,00"
        else {
            val parsed = amountText.toLongOrNull() ?: 0L
            val doubleValue = parsed / 100.0
            val indonesiaLocale = Locale.Builder()
                .setLanguage("id")
                .setRegion("ID")
                .build()

            String.format(indonesiaLocale, "Rp%,.2f", doubleValue)
        }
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
                onTabSelected = { index ->
                    currentNavigationIndex = index
                }
            )
        }
    ) { innerPadding ->
        StoraScreenWrapper(
            modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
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
                        val tabs = listOf("Keypad", "Library")

                        tabs.forEachIndexed { index, title ->
                            val isSelected = selectedTab == index

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .padding(4.dp)
                                    .background(
                                        color = if (isSelected) {
                                            MaterialTheme.colorScheme.surface
                                        } else {
                                            Color.Transparent
                                        },
                                        shape = RoundedCornerShape(6.dp)
                                    )
                                    .clickable {
                                        selectedTab = index
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = title,
                                    fontSize = 16.sp,
                                    fontWeight = if (isSelected) {
                                        FontWeight.Bold
                                    } else {
                                        FontWeight.Normal
                                    },
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.onBackground
                                    } else {
                                        MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (selectedTab == 0) {
                    KeypadContent(
                        formattedAmount = formattedAmount,
                        displayFontSize = displayFontSize,
                        amountText = amountText,
                        onKeyClick = { key ->
                            if (key == "C") {
                                amountText = "0"
                            } else if (key != "+") {
                                if (amountText == "0") {
                                    amountText = key
                                } else if (amountText.length < 11) {
                                    amountText += key
                                }
                            }
                        },
                        onChargeClicked = { onChargeClicked(formattedAmount) },
                        modifier = Modifier.weight(1f)
                    )
                } else {
                    LibraryContent(
                        formattedAmount = formattedAmount,
                        onChargeClicked = { onChargeClicked(formattedAmount) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Preview(name = "Checkout Orchestrator - Keypad View")
@Composable
fun CheckoutScreenKeypadPreview() {
    StoraNewTheme(darkTheme = false) {
        CheckoutScreen(onChargeClicked = {})
    }
}