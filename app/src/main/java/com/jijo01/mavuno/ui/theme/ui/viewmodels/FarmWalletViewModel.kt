// In a new package: com.jijo01.mavuno.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jijo01.mavuno.data.models.Transaction
import com.jijo01.mavuno.data.repository.TransactionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FarmWalletViewModel(private val repository: TransactionRepository) : ViewModel() {

    // StateFlow to hold the list of all transactions for the FarmWalletScreen
    val transactions: StateFlow<List<Transaction>> = repository.getAllTransactions()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // A StateFlow to calculate and hold the current running balance
    val currentBalance: StateFlow<Double> = transactions
        .map { transactionsList ->
            // Simple logic: Income minus Expenses
            transactionsList.sumOf {
                if (it.type == com.jijo01.mavuno.data.models.TransactionType.INCOME) it.amount else -it.amount
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0.0
        )

    /**
     * Called from AddTransactionScreen to save new data.
     */
    fun addTransaction(transaction: Transaction) {
        // Launch a coroutine in the ViewModel's scope to insert data safely
        viewModelScope.launch {
            repository.insertTransaction(transaction)
        }
    }
}