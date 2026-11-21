package com.example.gymtracker.viewmodel

import androidx.lifecycle.ViewModel
import com.example.gymtracker.repository.AuthRepository

class AuthViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {

    fun registration(
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {
        repository.registrationFunc(email, password) { success, message ->
            onResult(success, message)
        }
    }

    fun login(
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {
        repository.loginFunc(email, password) { success, message ->
            onResult(success, message)
        }
    }

    fun logout() {
        repository.logoutFunc()
    }

    fun getLoginUser(): String? {
        return repository.getLoginUser()
    }

    fun isLoggedIn(): Boolean {
        return repository.isLogin()
    }
}
