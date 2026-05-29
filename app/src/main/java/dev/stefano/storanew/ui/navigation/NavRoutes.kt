package dev.stefano.storanew.ui.navigation

import java.net.URLEncoder
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

object NavRoutes {
    const val CHECKOUT = "checkout"
    const val CREATE_ITEM = "create_item?itemId={itemId}"
    const val ITEM_MANAGEMENT = "item_management"
    const val LOGIN = "login"
    const val SIGN_IN = "signin"
    const val SIGN_UP = "signup"
    const val PASSWORD = "password/{email}"
    const val DEVICE_SETTINGS = "device_settings"
    const val PAYMENT_METHOD = "payment_method/{amount}"
    const val CASH_TENDER = "cash_tender/{amount}"
    const val TRANSACTION_SUCCESS = "transaction_success/{change}/{totalPaid}"
    const val TRANSACTIONS = "transactions"
    const val MORE = "more"
    const val PRINTER = "printer"
    const val TRANSACTION_DETAIL = "transaction_detail/{amount}/{date}/{receipt}/{description}"

    fun createItemRoute(itemId: Long = 0L): String =
        if (itemId > 0L) "create_item?itemId=$itemId" else "create_item"

    fun passwordRoute(email: String) = "password/$email"

    fun paymentMethodRoute(amount: String): String {
        val encoded = URLEncoder.encode(amount, StandardCharsets.UTF_8.toString())
        return "payment_method/$encoded"
    }

    fun cashTenderRoute(amount: String): String {
        val encoded = URLEncoder.encode(amount, StandardCharsets.UTF_8.toString())
        return "cash_tender/$encoded"
    }

    fun transactionSuccessRoute(change: String, totalPaid: String): String {
        val encodedChange = URLEncoder.encode(change, StandardCharsets.UTF_8.toString())
        val encodedTotalPaid = URLEncoder.encode(totalPaid, StandardCharsets.UTF_8.toString())
        return "transaction_success/$encodedChange/$encodedTotalPaid"
    }

    fun transactionDetailRoute(amount: String, date: String, receipt: String, description: String): String {
        val encodedAmount = URLEncoder.encode(amount, StandardCharsets.UTF_8.toString())
        val encodedDate = URLEncoder.encode(date, StandardCharsets.UTF_8.toString())
        val encodedReceipt = URLEncoder.encode(receipt, StandardCharsets.UTF_8.toString())
        val encodedDesc = URLEncoder.encode(description, StandardCharsets.UTF_8.toString())
        return "transaction_detail/$encodedAmount/$encodedDate/$encodedReceipt/$encodedDesc"
    }

    fun decode(value: String): String {
        return URLDecoder.decode(value, StandardCharsets.UTF_8.toString())
    }
}
