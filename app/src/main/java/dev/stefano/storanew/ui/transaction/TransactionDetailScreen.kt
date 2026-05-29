package dev.stefano.storanew.ui.transaction

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.components.StoraDivider
import dev.stefano.storanew.ui.theme.StoraNewTheme
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionDetailScreen(
    totalAmount: String,
    transactionDate: String,
    receiptNumber: String,
    description: String,
    onBackClicked: () -> Unit,
    onPrintReceiptClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "$totalAmount Sale",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClicked) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            StoraButton(
                onClick = onPrintReceiptClicked,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Print Receipt",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "CASH PAYMENT",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
            )

            Text(
                text = transactionDate,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))
            StoraDivider()

            DetailInfoRow(
                title = "Cash",
                value = totalAmount,
                leadingIcon = Icons.Default.Payments
            )

            DetailInfoRow(
                title = "Receipt $receiptNumber",
                value = "",
                leadingIcon = Icons.Default.Receipt
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "TICKET: Receipt $receiptNumber",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
            )

            Spacer(modifier = Modifier.height(16.dp))
            StoraDivider()

            val lines = description.split("\n").filter { it.isNotBlank() }
            var hasItems = false
            var noteText = ""

            lines.forEach { line ->
                if (line.startsWith("Note: ")) {
                    noteText = line.substringAfter("Note: ")
                } else if (line.contains(" = ")) {
                    hasItems = true
                    val parts = line.split(" = ")
                    val itemDetails = parts[0]
                    val lineTotal = parts[1]

                    val itemName = if (itemDetails.contains("x ")) {
                        itemDetails.substringAfter("x ").substringBefore(" @")
                    } else {
                        itemDetails.substringBefore(" @")
                    }
                    val initials = itemName.take(2).replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }

                    ItemOrderedRow(
                        initials = initials,
                        title = itemDetails,
                        price = lineTotal
                    )
                } else {
                    hasItems = true
                    ItemOrderedRow(
                        initials = "Cu",
                        title = line,
                        price = totalAmount
                    )
                }
            }

            if (!hasItems) {
                ItemOrderedRow(
                    initials = "Cu",
                    title = "Custom amount",
                    price = totalAmount
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "TOTAL",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
            )

            Spacer(modifier = Modifier.height(16.dp))
            StoraDivider()

            ItemOrderedRow(
                initials = "=",
                title = "Total",
                price = totalAmount,
                isBoldTotal = true
            )

            if (noteText.isNotBlank()) {
                Spacer(modifier = Modifier.height(32.dp))
                Text(
                    text = "TRANSACTION NOTE",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.03f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = noteText,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Normal,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

@Composable
private fun DetailInfoRow(
    title: String,
    value: String,
    leadingIcon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        if (value.isNotEmpty()) {
            Text(
                text = value,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
            )
        }
    }
    StoraDivider()
}

@Composable
private fun ItemOrderedRow(
    initials: String,
    title: String,
    price: String,
    isBoldTotal: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f),
                    shape = RoundedCornerShape(4.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = initials,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = if (isBoldTotal) FontWeight.Bold else FontWeight.Medium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = price,
                fontSize = 16.sp,
                fontWeight = if (isBoldTotal) FontWeight.Bold else FontWeight.Normal,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
    StoraDivider()
}

@Preview(name = "Light Mode", showBackground = true)
@Composable
fun TransactionDetailScreenPreview() {
    StoraNewTheme(darkTheme = false) {
        TransactionDetailScreen(
            totalAmount = "Rp8.080,00",
            transactionDate = "5/27/26 7:10 PM",
            receiptNumber = "#pEQy",
            description = "2x Kopi Susu @ Rp15.000 = Rp30.000\nNote: Kurang manis",
            onBackClicked = {},
            onPrintReceiptClicked = {}
        )
    }
}