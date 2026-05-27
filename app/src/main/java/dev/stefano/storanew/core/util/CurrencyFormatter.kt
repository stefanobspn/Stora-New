package dev.stefano.storanew.core.util

import java.util.Locale

private val indonesiaLocale: Locale = Locale.Builder()
    .setLanguage("id")
    .setRegion("ID")
    .build()

fun formatRupiah(amountInCents: Long): String {
    if (amountInCents == 0L) return "Rp0,00"
    val doubleValue = amountInCents / 100.0
    return String.format(indonesiaLocale, "Rp%,.2f", doubleValue)
}

fun formatRupiahWhole(amount: Long): String {
    return String.format(indonesiaLocale, "Rp%,d", amount)
}
