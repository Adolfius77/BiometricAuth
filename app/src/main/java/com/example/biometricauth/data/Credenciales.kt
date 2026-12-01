package com.example.biometricauth.data

val USER ="adolfo.ortega@gmail.com"

val PASSWORD = "123456"

fun authTication(user: String, password: String): Boolean{
    if(user.equals(USER, true) && password.equals(PASSWORD, true)){
        return true
    }
    return false
}

