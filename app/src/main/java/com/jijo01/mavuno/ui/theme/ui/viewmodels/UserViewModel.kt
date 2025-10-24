package com.jijo01.mavuno.ui.theme.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jijo01.mavuno.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: UserRepository) : ViewModel() {

    // Login result: true if credentials verified
    private val _loginResult = MutableStateFlow(false)
    val loginResult: StateFlow<Boolean> = _loginResult

    // Registration result: true if registration succeeds
    private val _registerResult = MutableStateFlow(false)
    val registerResult: StateFlow<Boolean> = _registerResult

    // ----------------------
    // Login using mobile + password
    // ----------------------
    fun login(mobile: String, password: String) {
        viewModelScope.launch {
            _loginResult.value = repository.verifyCredentials(mobile, password)
        }
    }

    // ----------------------
    // Register new user
    // ----------------------
    fun register(name: String, email: String, password: String, mobileNumber: String) {
        viewModelScope.launch {
            _registerResult.value = repository.registerUser(
                name = name,
                email = email,
                mobile = mobileNumber,
                password = password
            )
        }
    }

    // ----------------------
    // Placeholder for future OTP logic
    // ----------------------
    /*
    private val _loginStep = MutableStateFlow(LoginStep.CREDENTIALS)
    val loginStep: StateFlow<LoginStep> = _loginStep

    fun generateOtp(...) { ... }
    fun verifyOtp(...) { ... }
    enum class LoginStep { CREDENTIALS, OTP }
    */
}
