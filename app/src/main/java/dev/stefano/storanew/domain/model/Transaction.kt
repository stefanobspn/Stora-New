package dev.stefano.storanew.domain.model

data class Transaction(
    val id: Long = 0,
    val amountFormatted: String,
    val description: String,
    val timeFormatted: String,
    val timestamp: Long
)
