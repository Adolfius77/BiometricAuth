package com.example.biometricauth.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.biometricauth.data.PASSWORD
import com.example.biometricauth.data.USER
import com.example.biometricauth.data.UserDataStore
import com.example.biometricauth.data.authTication
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val dataStore = UserDataStore(application)

    var authStatus by mutableStateOf("")

    val isBiometricEnabled: StateFlow<Boolean> = dataStore.isBiometricEnabled.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = false
    )

    val savedUser: StateFlow<String> = dataStore.savedUser.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ""
    )

    val savedPassword: StateFlow<String> = dataStore.savedPassword.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ""
    )

    val isLoggedIn: StateFlow<Boolean> = dataStore.isLoggedIn.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = false
    )

    fun setBiometricEnabled(enabled: Boolean) {
        viewModelScope.launch {
            dataStore.setBiometricEnabled(enabled)
        }
    }

    fun login(
        user: String,
        password: String,
        toHome: () -> Unit,
        onTriggerBiometric: () -> Unit
    ) {
        if (user.isBlank() && password.isBlank()) {
            if (isBiometricEnabled.value) {
                onTriggerBiometric()
            } else {
                authStatus = "Por favor ingresa usuario y contraseña"
            }
            return
        }

        if (user.isBlank() || password.isBlank()) {
            authStatus = "Por favor ingresa usuario y contraseña completos"
            return
        }

        if (authTication(user, password)) {
            authStatus = ""
            viewModelScope.launch {
                dataStore.saveUserCredentials(user, password)
                dataStore.setLoggedIn(true)
                toHome()
            }
        } else {
            authStatus = "Usuario o contraseña incorrectos"
        }
    }

    fun loginWithBiometricSuccess(toHome: () -> Unit) {
        viewModelScope.launch {
            val sUser = savedUser.value
            val sPass = savedPassword.value
            if (sUser.isNotEmpty() && sPass.isNotEmpty() && authTication(sUser, sPass)) {
                authStatus = ""
                dataStore.setLoggedIn(true)
                toHome()
            } else {
                dataStore.saveUserCredentials(USER, PASSWORD)
                dataStore.setLoggedIn(true)
                authStatus = ""
                toHome()
            }
        }
    }

    fun logout(toLogin: () -> Unit) {
        viewModelScope.launch {
            val enabled = isBiometricEnabled.value
            dataStore.logout(enabled)
            authStatus = ""
            toLogin()
        }
    }

    fun clearStatus() {
        authStatus = ""
    }
}
