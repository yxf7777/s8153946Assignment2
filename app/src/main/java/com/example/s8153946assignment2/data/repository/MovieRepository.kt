// 🧠 MovieRepository
// Handles API communication for login and movie data retrieval.
// Acts as the single source of truth between ViewModels and ApiService.
package com.example.s8153946assignment2.data.repository

import com.example.s8153946assignment2.data.remote.DashboardResponse

import com.example.s8153946assignment2.data.model.LoginRequest
import com.example.s8153946assignment2.data.remote.ApiService
import javax.inject.Inject

class MovieRepository @Inject constructor(
    private val api: ApiService
) {
    suspend fun login(campus: String, username: String, password: String) =
        api.login(campus, LoginRequest(username, password))

    suspend fun getMovies(keypass: String): DashboardResponse =
        api.getDashboard(keypass)
}
