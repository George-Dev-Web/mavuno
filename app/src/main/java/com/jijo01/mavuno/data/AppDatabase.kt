package com.jijo01.mavuno.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.jijo01.mavuno.data.dao.TransactionDao
import com.jijo01.mavuno.data.dao.UserDao
import com.jijo01.mavuno.data.models.Transaction
import com.jijo01.mavuno.data.models.User

/**
 * The main Room Database class for the application.
 * Defines the database configuration and the DAOs (Data Access Objects).
 */
@Database(
    entities = [Transaction::class, User::class], // Include all entities
    version = 1, // Increment when schema changes
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    // DAOs
    abstract fun transactionDao(): TransactionDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var Instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mavuno_database"
                )
                    .fallbackToDestructiveMigration() // wipes db if schema changes
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
