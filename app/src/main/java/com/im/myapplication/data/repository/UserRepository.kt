package com.im.myapplication.data.repository

import com.im.myapplication.data.model.User
import com.im.myapplication.data.network.RetrofitClient

class UserRepository {
    private val api = RetrofitClient.api

    suspend fun getUsers(): List<User> = api.getUsers()
    suspend fun getUserDetail(id: Int): User = api.geUserDetail(id)
}
