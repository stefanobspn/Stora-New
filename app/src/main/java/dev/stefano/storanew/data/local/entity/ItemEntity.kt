package dev.stefano.storanew.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import dev.stefano.storanew.domain.model.Item

@Entity(tableName = "items")
data class ItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val description: String,
    val price: Long,
    val unit: String,
    val stock: Int
) {
    fun toDomain(): Item = Item(
        id = id,
        name = name,
        description = description,
        price = price,
        unit = unit,
        stock = stock
    )

    companion object {
        fun fromDomain(item: Item): ItemEntity = ItemEntity(
            id = item.id,
            name = item.name,
            description = item.description,
            price = item.price,
            unit = item.unit,
            stock = item.stock
        )
    }
}
