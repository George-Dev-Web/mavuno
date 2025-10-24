package com.jijo01.mavuno.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val email: String,
    val password: String,
    val mobileNumber: String,
//    val otp: String? = null // optional field for OTP login / forgot password
)
