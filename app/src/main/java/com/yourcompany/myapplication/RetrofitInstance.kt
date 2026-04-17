package com.yourcompany.myapplication

import com.yourcompany.myapplication.api.UserApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://69e186c9b1cb62b9f316f001.mockapi.io/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: UserApiService = retrofit.create(UserApiService::class.java)
}