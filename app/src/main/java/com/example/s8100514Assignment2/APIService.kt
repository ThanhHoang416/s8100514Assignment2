package com.example.s8100514Assignment2

import com.example.s8100514Assignment2.Entity
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Response

//define the login value
data class loginRequest(
    val username: String,
    val password: String
)

//login response
data class loginResponse(
    val keypass: String
)

data class DashboardResponse(
    val entities: List<Entity>,
    val entityTotal: Int
)


interface ApiService{

    //login to API
    @POST("footscray/auth")
    suspend fun login(@Body request: loginRequest): Response<loginResponse>

    //Taking the data from API
    @GET("dashboard/{keypass}")
    suspend fun receiveData(@Path("keypass") keypass : String): Response<DashboardResponse>
}