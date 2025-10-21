package com.example.s8100514Assignment2

import android.util.Log
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import java.lang.Exception
import retrofit2.HttpException
import java.io.IOException


@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: Repository
): ViewModel(){
    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState

    fun Login(username: String, password: String) {
        viewModelScope.launch {
            try {
                //Log.d("LoginDebug", "username: [$username], password: [$password]")

                val response = repository.login(username, password)
                //
                //Log.d("LoginDebug", "Login response: ${response.code()}")
                if (response.isSuccessful) {
                    val keypass = response.body()?.keypass
                    if (!keypass.isNullOrEmpty()) {
                        //Log.d("LoginDebug", "Login success! Keypass = $keypass")
                        repository.saveKeypass(keypass)
                        //Log.d("check", "newkeypass = ${repository.debugKeypass()}")
                        //Log.d("check", "newkeypass = ${repository.debugKeypass()}")
                        _loginState.value = LoginState.Success(keypass)
                    } else {
                        //Log.e("LoginFail", "Login success but keypass is missing")
                        _loginState.value = LoginState.Error("Login successful but keypass missing in API")
                    }
                }else {
                    val errorBody = response.errorBody()?.string()
                    //Log.e("LoginFail", "Code = ${response.code()}, Error = ${response.errorBody()?.string()}"

                    _loginState.value = LoginState.Error("Incorrect username or password")



                }

            } catch (e: IOException) {
                _loginState.value = LoginState.Error("Netowrk error")
            } catch (e: HttpException) {
                _loginState.value = LoginState.Error("Http error, ${e.code()}")
            } catch (e: Exception) {
                _loginState.value = LoginState.Error("Unknow error, ${e.message}")
            }

        }
    }
}