package dev.stefano.storanew.ui.checkout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.core.util.formatRupiah
import dev.stefano.storanew.domain.model.CartItem
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.theme.StoraNewTheme

@Composable
fun CurrentSaleDrawer(
    cartItems: List<CartItem>,
    totalAmountFormatted: String,
    onDismissRequest: () -> Unit,
    onChargeClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalCount = cartItems.sumOf { it.quantity }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .padding(bottom = 24.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            IconButton(
                onClick = onDismissRequest,
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }

            Text(
                text = "Current sale ($totalCount)",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.align(Alignment.Center),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
            cartItems.forEach { item ->
                val priceFormatted = formatRupiah(item.priceInCents * item.quantity)
                val label = if (item.quantity > 1) "${item.name} x${item.quantity}" else item.name
                SaleLineItem(label = label, amount = priceFormatted)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        StoraButton(
            onClick = onChargeClicked,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Charge $totalAmountFormatted",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun SaleLineItem(
    label: String,
    amount: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = amount,
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Composable
fun CurrentSaleDrawerPreview() {
    StoraNewTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.surface) {
            CurrentSaleDrawer(
                cartItems = listOf(
                    CartItem("Custom amount", 8000),
                    CartItem("Test item", 800000)
                ),
                totalAmountFormatted = "Rp8.080,00",
                onDismissRequest = {},
                onChargeClicked = {}
            )
        }
    }
}