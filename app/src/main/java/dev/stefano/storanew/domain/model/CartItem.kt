package dev.stefano.storanew.domain.model

data class CartItem(
    val name: String,
    val priceInCents: Long,
    val quantity: Int = 1
)
