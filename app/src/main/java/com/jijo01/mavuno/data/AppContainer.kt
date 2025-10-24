package com.jijo01.mavuno.data

import android.content.Context
import com.jijo01.mavuno.data.repository.TransactionRepository
import com.jijo01.mavuno.data.repository.UserRepository

interface AppContainer {
    val transactionRepository: TransactionRepository
    val userRepository: UserRepository
}

class AppDataContainer(private val context: Context) : AppContainer {

    private val database: AppDatabase by lazy { AppDatabase.getDatabase(context) }

    override val transactionRepository: TransactionRepository by lazy {
        TransactionRepository(database.transactionDao())
    }

    override val userRepository: UserRepository by lazy {
        UserRepository(database.userDao())
    }
}

//
//interface AppContainer {
//    val transactionRepository: TransactionRepository
//}
//
//
//class AppDataContainer(private val context: Context) : AppContainer {
//
//    // Lazy initialization ensures database is only created when needed
//    private val database: AppDatabase by lazy {
//        AppDatabase.getDatabase(context)
//    }
//
//    // Provides a single instance of TransactionRepository
//    override val transactionRepository: TransactionRepository by lazy {
//        TransactionRepository(database.transactionDao())
//    }
//}
