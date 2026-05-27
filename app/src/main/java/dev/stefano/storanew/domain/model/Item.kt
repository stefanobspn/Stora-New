package dev.stefano.storanew.domain.model

data class Item(
    val id: Long = 0,
    val name: String,
    val description: String,
    val price: Long,
    val unit: String,
    val stock: Int
)
