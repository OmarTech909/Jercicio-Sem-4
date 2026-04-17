package com.yourcompany.myapplication.api

import com.yourcompany.myapplication.data.User
import retrofit2.http.GET

interface UserApiService {
    @GET("USER")
    suspend fun getUsers(): List<User>
}