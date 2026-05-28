package dev.stefano.storanew.domain.repository

import kotlinx.coroutines.flow.Flow
import dev.stefano.storanew.domain.model.Item

interface ItemRepository {
    fun getAllItems(): Flow<List<Item>>
    suspend fun getItemById(id: Long): Item?
    suspend fun insertItem(item: Item)
    suspend fun deleteItem(item: Item)
}
