package dev.stefano.storanew.ui.checkout

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.components.StoraTextField
import dev.stefano.storanew.ui.theme.StoraNewTheme
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CashTenderScreen(
    amountToPay: String,
    onBackClicked: () -> Unit,
    onTenderClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var cashInputByCashier by remember { mutableStateOf("") }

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
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    visualTransformation = ThousandSeparatorTransformation(),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            StoraButton(
                onClick = {
                    val finalPaid = if (cashInputByCashier.isEmpty()) {
                        amountToPay
                    } else {
                        val parsed = cashInputByCashier.toLongOrNull() ?: 0L

                        val indonesiaLocale = Locale("id", "ID")

                        String.format(
                            indonesiaLocale,
                            "Rp%,d",
                            parsed
                        )
                    }

                    onTenderClicked(finalPaid)
                },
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

class ThousandSeparatorTransformation : VisualTransformation {

    override fun filter(text: AnnotatedString): TransformedText {
        val input = text.text

        if (input.isEmpty()) {
            return TransformedText(
                AnnotatedString(""),
                OffsetMapping.Identity
            )
        }

        val formatted = formatThousands(input)

        return TransformedText(
            AnnotatedString(formatted),
            object : OffsetMapping {

                override fun originalToTransformed(offset: Int): Int {
                    val safeOffset = offset.coerceAtMost(input.length)

                    val separatorCount =
                        formatted.take(safeOffset)
                            .count { it == '.' }

                    return safeOffset + separatorCount
                }

                override fun transformedToOriginal(offset: Int): Int {
                    val safeOffset = offset.coerceAtMost(formatted.length)

                    val separatorCount =
                        formatted.take(safeOffset)
                            .count { it == '.' }

                    return (safeOffset - separatorCount)
                        .coerceAtLeast(0)
                }
            }
        )
    }

    private fun formatThousands(value: String): String {
        return try {
            val number = value.toLong()

            val symbols = DecimalFormatSymbols().apply {
                groupingSeparator = '.'
            }

            DecimalFormat("#,###", symbols)
                .format(number)

        } catch (_: Exception) {
            value
        }
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Composable
fun CashTenderScreenPreview() {
    StoraNewTheme(darkTheme = false) {
        CashTenderScreen(
            amountToPay = "Rp8.080",
            onBackClicked = {},
            onTenderClicked = {}
        )
    }
}