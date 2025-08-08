package com.example.feature_login.ui

import android.util.Patterns
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    private val _emailError = MutableStateFlow<String?>(null)
    val emailError: StateFlow<String?> = _emailError.asStateFlow()

    private val _isFormValid = MutableStateFlow(false)
    val isFormValid: StateFlow<Boolean> = _isFormValid.asStateFlow()


    private var email: String = ""
    private var password: String = ""

    fun validateEmail(email: String) {
        this.email = email
        _emailError.value = when {
            email.isEmpty() -> null
            !isEmailValid(email) -> "Некорректный email"
            else -> null
        }
        validateForm()
    }

    fun setPassword(password: String) {
        this.password = password
        validateForm()
    }

    private fun validateForm() {
        _isFormValid.value = isEmailValid(email) && password.isNotEmpty()
    }

    private fun isEmailValid(email: String): Boolean {
        val pattern = Patterns.EMAIL_ADDRESS
        return pattern.matcher(email).matches()
    }
}
