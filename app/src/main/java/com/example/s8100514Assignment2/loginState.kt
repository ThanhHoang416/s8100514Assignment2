package com.example.s8100514Assignment2

sealed class LoginState{
    object Idle: LoginState()
data class Success(val keypass: String?): LoginState()
data class Error(val message: String?): LoginState()
}