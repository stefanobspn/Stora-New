package dev.stefano.storanew.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import dev.stefano.storanew.core.printer.BluetoothPrinterManager
import dev.stefano.storanew.data.local.AppDatabase
import dev.stefano.storanew.data.local.dao.ItemDao
import dev.stefano.storanew.data.local.dao.TransactionDao
import dev.stefano.storanew.data.local.dao.UserDao
import dev.stefano.storanew.data.repository.ItemRepositoryImpl
import dev.stefano.storanew.data.repository.TransactionRepositoryImpl
import dev.stefano.storanew.data.repository.UserRepositoryImpl
import dev.stefano.storanew.domain.repository.ItemRepository
import dev.stefano.storanew.domain.repository.TransactionRepository
import dev.stefano.storanew.domain.repository.UserRepository

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "stora_database"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideItemDao(database: AppDatabase): ItemDao {
        return database.itemDao()
    }

    @Provides
    @Singleton
    fun provideItemRepository(itemDao: ItemDao): ItemRepository {
        return ItemRepositoryImpl(itemDao)
    }

    @Provides
    @Singleton
    fun provideTransactionDao(database: AppDatabase): TransactionDao {
        return database.transactionDao()
    }

    @Provides
    @Singleton
    fun provideTransactionRepository(transactionDao: TransactionDao): TransactionRepository {
        return TransactionRepositoryImpl(transactionDao)
    }

    @Provides
    @Singleton
    fun provideUserDao(database: AppDatabase): UserDao {
        return database.userDao()
    }

    @Provides
    @Singleton
    fun provideUserRepository(userDao: UserDao): UserRepository {
        return UserRepositoryImpl(userDao)
    }

    @Provides
    @Singleton
    fun provideBluetoothPrinterManager(@ApplicationContext context: Context): BluetoothPrinterManager {
        return BluetoothPrinterManager(context)
    }
}
