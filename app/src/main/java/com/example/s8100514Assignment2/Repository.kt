package com.example.s8100514Assignment2

import android.util.Log
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject



class Repository @Inject constructor(

    private val apiService: ApiService

){

    suspend fun login(username: String, password:String): Response<loginResponse> {

        val request = loginRequest(username, password)

        return apiService.login(request)

    }
    @Volatile
    var newKeypass: String? = null

    fun saveKeypass(keypass: String) {
        //Log.d("Repository", "✅ saved keypass = $keypass")
        newKeypass = keypass
    }
    fun debugKeypass(): String? {
        return newKeypass
    }

    suspend fun receiveData(): Response<DashboardResponse> {

        val keypass = newKeypass
        if (keypass == null) {
            //Log.e("Repository", "❌ KEYPASS NULL — không thể gọi API!")
            return Response.error(
                401,
                ResponseBody.create(null, "No keypass set")
            )
        }

        //Log.d("Repository", "Gọi API /dashboard với keypass: $keypass")

        return apiService.receiveData(keypass)
    }
}


