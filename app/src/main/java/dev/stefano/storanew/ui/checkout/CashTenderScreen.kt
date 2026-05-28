package dev.stefano.storanew.ui.checkout

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.core.util.ThousandSeparatorTransformation
import dev.stefano.storanew.core.util.formatRupiah
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.components.StoraTextField
import dev.stefano.storanew.ui.theme.StoraNewTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CashTenderScreen(
    amountToPay: String,
    onBackClicked: () -> Unit,
    onTenderClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var cashInputByCashier by remember { mutableStateOf("") }

    val payCents = remember(amountToPay) {
        amountToPay.filter { it.isDigit() }.toLongOrNull() ?: 0L
    }

    val enteredCents = remember(cashInputByCashier) {
        if (cashInputByCashier.isEmpty()) payCents
        else (cashInputByCashier.toLongOrNull() ?: 0L) * 100L
    }

    val isAmountInsufficient = enteredCents < payCents

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "$amountToPay Cash",
                        fontSize = 16.sp,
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
            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Rp",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    modifier = Modifier.padding(end = 8.dp)
                )

                StoraTextField(
                    value = cashInputByCashier,
                    onValueChange = { newValue ->
                        val digitsOnly = newValue.filter { it.isDigit() }
                        if (digitsOnly.length <= 9) {
                            cashInputByCashier = digitsOnly
                        }
                    },
                    placeholderText = "0",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    visualTransformation = ThousandSeparatorTransformation(),
                    modifier = Modifier.weight(1f)
                )
            }

            if (isAmountInsufficient) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Insufficient cash amount",
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            StoraButton(
                onClick = {
                    val tendered = if (cashInputByCashier.isEmpty()) {
                        amountToPay
                    } else {
                        formatRupiah((cashInputByCashier.toLongOrNull() ?: 0L) * 100L)
                    }
                    onTenderClicked(tendered)
                },
                enabled = !isAmountInsufficient,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Tender",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Composable
fun CashTenderScreenPreview() {
    StoraNewTheme(darkTheme = false) {
        CashTenderScreen(
            amountToPay = "Rp8.080,00",
            onBackClicked = {},
            onTenderClicked = {}
        )
    }
}