package com.matias_galvan.data.remote

import com.matias_galvan.data.model.User
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}