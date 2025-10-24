// In package: com.jijo01.mavuno.data.models

package com.jijo01.mavuno.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Defines the Transaction data model and its corresponding Room Entity (database table).
 */
@Entity(tableName = "transactions")
data class Transaction(
    // Primary key, automatically generated for each new entry
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // Type can be INCOME (money coming in) or EXPENSE (money going out)
    val type: TransactionType,

    // The amount of money involved in the transaction
    val amount: Double,

    // A brief description or note about the transaction
    val description: String,

    // Timestamp when the transaction was recorded (used for ordering/history)
    val date: Long = System.currentTimeMillis()
)

/**
 * Enum to clearly distinguish between income and expense transactions.
 */
enum class TransactionType {
    INCOME, EXPENSE
}