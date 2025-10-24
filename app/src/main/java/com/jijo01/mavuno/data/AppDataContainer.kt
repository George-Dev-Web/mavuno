import android.content.Context
import com.jijo01.mavuno.data.repository.TransactionRepository
import com.jijo01.mavuno.data.AppContainer
import com.jijo01.mavuno.data.AppDatabase

/**
 * Concrete implementation of AppContainer that provides instances of dependencies.
 */
class AppDataContainer(private val context: Context) : AppContainer {

    /**
     * Lazily creates a singleton instance of the TransactionRepository.
     * The database and DAO are created only when the repository is first needed.
     */
    override val transactionRepository: TransactionRepository by lazy {
        // Here is the key part:
        // 1. Get the database instance.
        val database = AppDatabase.getDatabase(context)
        // 2. Use the database to get the DAO.
        val transactionDao = database.transactionDao()
        // 3. Provide the DAO to the repository.
        TransactionRepository(transactionDao)
    }
}