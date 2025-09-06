package com.im.myapplication.data.network

import com.im.myapplication.data.model.User
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>

    @GET("users/{id}")
    suspend fun geUserDetail(@Path("id") id: Int): User
}
