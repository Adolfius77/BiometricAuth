package com.example.biometricauth.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.biometricauth.data.authTication

class LoginViewModel: ViewModel() {
    var authStatus by mutableStateOf("")

    fun login(user: String, password: String, toHome: () -> Unit){
        if(authTication(user, password)){
            toHome()
        }else{
            authStatus = "Usuario o contraseña incorrectos"
        }
    }
}
