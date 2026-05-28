package dev.stefano.storanew.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
import dev.stefano.storanew.data.local.dao.ItemDao
import dev.stefano.storanew.data.local.entity.ItemEntity
import dev.stefano.storanew.domain.model.Item
import dev.stefano.storanew.domain.repository.ItemRepository

@Singleton
class ItemRepositoryImpl @Inject constructor(
    private val itemDao: ItemDao
) : ItemRepository {

    override fun getAllItems(): Flow<List<Item>> {
        return itemDao.getAllItems().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getItemById(id: Long): Item? {
        return itemDao.getItemById(id)?.toDomain()
    }

    override suspend fun insertItem(item: Item) {
        itemDao.insertItem(ItemEntity.fromDomain(item))
    }

    override suspend fun deleteItem(item: Item) {
        itemDao.deleteItem(ItemEntity.fromDomain(item))
    }
}
