package dev.stefano.storanew.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import dev.stefano.storanew.data.local.dao.ItemDao
import dev.stefano.storanew.data.local.entity.ItemEntity

@Database(entities = [ItemEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun itemDao(): ItemDao
}
