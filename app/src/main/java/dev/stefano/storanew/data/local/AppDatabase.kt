package dev.stefano.storanew.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import dev.stefano.storanew.data.local.dao.ItemDao
import dev.stefano.storanew.data.local.dao.TransactionDao
import dev.stefano.storanew.data.local.dao.UserDao
import dev.stefano.storanew.data.local.entity.ItemEntity
import dev.stefano.storanew.data.local.entity.TransactionEntity
import dev.stefano.storanew.data.local.entity.UserEntity

@Database(entities = [ItemEntity::class, TransactionEntity::class, UserEntity::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun itemDao(): ItemDao
    abstract fun transactionDao(): TransactionDao
    abstract fun userDao(): UserDao
}
