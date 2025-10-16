package com.example.s8153946assignment2.data.remote

import com.example.s8153946assignment2.data.model.LoginRequest
import com.example.s8153946assignment2.data.model.LoginResponse
import com.example.s8153946assignment2.data.model.Movie
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

data class DashboardResponse(
    val entities: List<Movie>,
    val entityTotal: Int
)

interface ApiService {


    @POST("{campus}/auth")
    suspend fun login(
        @Path("campus") campus: String,
        @Body loginRequest: LoginRequest
    ): LoginResponse


    @GET("dashboard/{keypass}")
    suspend fun getDashboard(
        @Path("keypass") keypass: String
    ): DashboardResponse
}
