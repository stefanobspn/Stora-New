package dev.stefano.storanew.domain.repository

import kotlinx.coroutines.flow.Flow
import dev.stefano.storanew.domain.model.Transaction

interface TransactionRepository {
    fun getAllTransactions(): Flow<List<Transaction>>
    suspend fun insertTransaction(transaction: Transaction)
}
