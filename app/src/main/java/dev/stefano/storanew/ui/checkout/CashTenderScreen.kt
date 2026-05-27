package dev.stefano.storanew.ui.checkout

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.components.StoraTextField
import dev.stefano.storanew.ui.theme.StoraNewTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CashTenderScreen(
    amountToPay: String,
    onBackClicked: () -> Unit,
    onTenderClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    var cashReceived by remember { mutableStateOf("") }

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
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            StoraTextField(
                value = cashReceived,
                onValueChange = { cashReceived = it },
                placeholderText = amountToPay,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            StoraButton(
                onClick = onTenderClicked,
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

@Preview(name = "Dark Mode", showBackground = true)
@Composable
fun CashTenderScreenDarkPreview() {
    StoraNewTheme(darkTheme = true) {
        CashTenderScreen(
            amountToPay = "Rp8.080,00",
            onBackClicked = {},
            onTenderClicked = {}
        )
    }
}