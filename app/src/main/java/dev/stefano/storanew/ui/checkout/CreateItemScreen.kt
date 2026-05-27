package dev.stefano.storanew.ui.checkout

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.components.StoraTextField
import dev.stefano.storanew.ui.theme.StoraNewTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateItemScreen(
    onBackClicked: () -> Unit,
    onSaveClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Create Item",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClicked) {
                        Icon(
                            imageVector = Icons.Default.Close,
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

            // NAME
            StoraTextField(
                value = name,
                onValueChange = { name = it },
                placeholderText = "Name",
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // DESCRIPTION
            StoraTextField(
                value = description,
                onValueChange = { description = it },
                placeholderText = "Description",
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "PRICE AND INVENTORY",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
                modifier = Modifier.padding(start = 4.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // PRICE
            StoraTextField(
                value = price,
                onValueChange = { newValue ->
                    val digitsOnly = newValue.filter { it.isDigit() }

                    if (digitsOnly.length <= 9) {
                        price = digitsOnly
                    }
                },
                placeholderText = "Price",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                visualTransformation = ThousandSeparatorTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // UNIT
            StoraTextField(
                value = unit,
                onValueChange = { unit = it },
                placeholderText = "Unit (e.g. per item, pc)",
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // STOCK
            StoraTextField(
                value = stock,
                onValueChange = { newValue ->
                    stock = newValue.filter { it.isDigit() }
                },
                placeholderText = "Stock Amount",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(48.dp))

            StoraButton(
                onClick = {
                    val parsedPrice = price.toLongOrNull() ?: 0L
                    val parsedStock = stock.toIntOrNull() ?: 0

                    // nanti tinggal save ke DB
                    println(parsedPrice)
                    println(parsedStock)

                    onSaveClicked()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Save Item",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Composable
fun CreateItemScreenPreview() {
    StoraNewTheme(darkTheme = false) {
        CreateItemScreen(
            onBackClicked = {},
            onSaveClicked = {}
        )
    }
}

@Preview(name = "Dark Mode", showBackground = true)
@Composable
fun CreateItemScreenDarkPreview() {
    StoraNewTheme(darkTheme = true) {
        CreateItemScreen(
            onBackClicked = {},
            onSaveClicked = {}
        )
    }
}