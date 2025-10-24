// In package: com.jijo01.mavuno.data.dao

package com.jijo01.mavuno.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.jijo01.mavuno.data.models.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {
    /**
     * Inserts a new transaction into the database.
     * The 'suspend' keyword means this must be called from a Coroutine.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: Transaction)

    /**
     * Retrieves all transactions from the table, ordered by date (most recent first).
     * Returns a Flow, which is a reactive stream of data.
     */
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<Transaction>>

    /**
     * Calculates the sum of all transactions marked as INCOME.
     */
    @Query("SELECT SUM(amount) FROM transactions WHERE type = 0") // INCOME enum is ordinal 0
    fun getTotalIncome(): Flow<Double?>

    /**
     * Calculates the sum of all transactions marked as EXPENSE.
     */
    @Query("SELECT SUM(amount) FROM transactions WHERE type = 1") // EXPENSE enum is ordinal 1
    fun getTotalExpense(): Flow<Double?>
}