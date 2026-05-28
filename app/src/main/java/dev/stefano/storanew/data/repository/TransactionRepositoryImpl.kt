package dev.stefano.storanew.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
import dev.stefano.storanew.data.local.dao.TransactionDao
import dev.stefano.storanew.data.local.entity.TransactionEntity
import dev.stefano.storanew.domain.model.Transaction
import dev.stefano.storanew.domain.repository.TransactionRepository

@Singleton
class TransactionRepositoryImpl @Inject constructor(
    private val transactionDao: TransactionDao
) : TransactionRepository {

    override fun getAllTransactions(): Flow<List<Transaction>> {
        return transactionDao.getAllTransactions().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun insertTransaction(transaction: Transaction) {
        transactionDao.insertTransaction(TransactionEntity.fromDomain(transaction))
    }
}
