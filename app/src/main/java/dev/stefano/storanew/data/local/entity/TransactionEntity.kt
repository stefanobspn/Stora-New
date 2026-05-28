package dev.stefano.storanew.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import dev.stefano.storanew.domain.model.Transaction

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val amountFormatted: String,
    val description: String,
    val timeFormatted: String,
    val timestamp: Long
) {
    fun toDomain(): Transaction = Transaction(
        id = id,
        amountFormatted = amountFormatted,
        description = description,
        timeFormatted = timeFormatted,
        timestamp = timestamp
    )

    companion object {
        fun fromDomain(transaction: Transaction): TransactionEntity = TransactionEntity(
            id = transaction.id,
            amountFormatted = transaction.amountFormatted,
            description = transaction.description,
            timeFormatted = transaction.timeFormatted,
            timestamp = transaction.timestamp
        )
    }
}
