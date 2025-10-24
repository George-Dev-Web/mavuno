package com.jijo01.mavuno.data.repository

import com.jijo01.mavuno.data.dao.UserDao
import com.jijo01.mavuno.data.models.User
import java.security.MessageDigest

class UserRepository(private val userDao: UserDao) {

    // ----------------------
    // Password hashing
    // ----------------------
    fun hashPassword(password: String): String {
        val bytes = password.toByteArray()
        val md = MessageDigest.getInstance("SHA-256")
        val digest = md.digest(bytes)
        return digest.joinToString("") { "%02x".format(it) }
    }

    // ----------------------
    // Register user
    // ----------------------
    suspend fun registerUser(name: String, email: String, mobile: String, password: String): Boolean {
        return try {
            val hashed = hashPassword(password)
            val user = User(name = name, email = email, mobileNumber = mobile, passwordHash = hashed)
            userDao.registerUser(user)
            true
        } catch (e: Exception) {
            false
        }
    }

    // ----------------------
    // Verify credentials
    // ----------------------
    suspend fun verifyCredentials(mobile: String, password: String): Boolean {
        val user = userDao.getUserByMobile(mobile)
        return user?.passwordHash == hashPassword(password)
    }

    // ----------------------
    // OTP functions for later
    // ----------------------
    /*
    suspend fun saveOtp(mobile: String, otp: String) { ... }
    suspend fun verifyOtp(mobile: String, otp: String): Boolean { ... }
    */
}
