package dev.stefano.storanew.core.util

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols

class ThousandSeparatorTransformation : VisualTransformation {

    override fun filter(text: AnnotatedString): TransformedText {
        val input = text.text

        if (input.isEmpty()) {
            return TransformedText(AnnotatedString(""), OffsetMapping.Identity)
        }

        val formatted = formatThousands(input)

        return TransformedText(
            AnnotatedString(formatted),
            object : OffsetMapping {
                override fun originalToTransformed(offset: Int): Int {
                    val safeOffset = offset.coerceAtMost(input.length)
                    val separatorCount = formatted.take(safeOffset).count { it == '.' }
                    return safeOffset + separatorCount
                }

                override fun transformedToOriginal(offset: Int): Int {
                    val safeOffset = offset.coerceAtMost(formatted.length)
                    val separatorCount = formatted.take(safeOffset).count { it == '.' }
                    return (safeOffset - separatorCount).coerceAtLeast(0)
                }
            }
        )
    }

    private fun formatThousands(value: String): String {
        return try {
            val number = value.toLong()
            val symbols = DecimalFormatSymbols().apply { groupingSeparator = '.' }
            DecimalFormat("#,###", symbols).format(number)
        } catch (_: Exception) {
            value
        }
    }
}
