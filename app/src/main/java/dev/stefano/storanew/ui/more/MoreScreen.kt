package dev.stefano.storanew.ui.more

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.ui.components.StoraBottomBar
import dev.stefano.storanew.ui.components.StoraScreenWrapper
import dev.stefano.storanew.ui.theme.StoraNewTheme

@Composable
fun MoreScreen(
    onItemsClicked: () -> Unit,
    onTransactionsClicked: () -> Unit,
    onSignOutClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    var currentNavigationIndex by remember { mutableIntStateOf(2) } // Index 2 biasanya untuk tab More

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
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // --- HEADER PROFILE SAKTI (Meniru atas Square POS) ---
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "S", // Inisial Stora / Stefano
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = "Stefano",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "stefano.bspn@gmail.com",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f))

                // --- ITEM MENU LIST 1: ITEMS ---
                MoreMenuItemRow(
                    title = "Items",
                    icon = Icons.Default.ListAlt,
                    onClick = onItemsClicked
                )

                // --- ITEM MENU LIST 2: TRANSACTIONS ---
                MoreMenuItemRow(
                    title = "Transactions",
                    icon = Icons.Default.ReceiptLong,
                    onClick = onTransactionsClicked
                )

                Spacer(modifier = Modifier.height(48.dp))

                // --- TOMBOL SIGN OUT TEXT BUTTON (Gaya Square POS Gambar 2) ---
                Text(
                    text = "Sign Out",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFD32F2F), // Merah tegas standar material sign out
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clickable { onSignOutClicked() }
                        .wrapContentHeight(Alignment.CenterVertically)
                )

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun MoreMenuItemRow(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            modifier = Modifier.size(28.dp)
        )

        Spacer(modifier = Modifier.width(20.dp))

        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f)
        )

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f),
            modifier = Modifier.size(24.dp)
        )
    }
    HorizontalDivider(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f))
}

@Preview(name = "Light Mode", showBackground = true)
@Composable
fun MoreScreenPreview() {
    StoraNewTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            MoreScreen(
                onItemsClicked = {},
                onTransactionsClicked = {},
                onSignOutClicked = {}
            )
        }
    }
}