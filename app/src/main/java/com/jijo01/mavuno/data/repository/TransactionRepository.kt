package com.jijo01.mavuno.data.repository

import com.jijo01.mavuno.data.dao.TransactionDao
import com.jijo01.mavuno.data.models.Transaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

/**
 * Repository for handling all transaction-related data operations.
 */
class TransactionRepository(private val transactionDao: TransactionDao) {

    // Returns all transactions as a Flow so the UI can reactively update.
    fun getAllTransactions(): Flow<List<Transaction>> {
        return transactionDao.getAllTransactions()
    }

    /**
     * Returns the wallet balance as a Flow: total income minus total expenses.
     * Uses combine to merge two Flows into one computed value.
     */
    fun getWalletBalance(): Flow<Double> {
        val incomeFlow = transactionDao.getTotalIncome()
        val expenseFlow = transactionDao.getTotalExpense()

        return combine(incomeFlow, expenseFlow) { income, expense ->
            (income ?: 0.0) - (expense ?: 0.0)
        }
    }

    // Inserts a transaction on a background thread.
    suspend fun insertTransaction(transaction: Transaction) {
        transactionDao.insertTransaction(transaction)
    }
}
