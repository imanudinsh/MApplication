package com.im.myapplication.data.model

data class User (
    val id: Int,
    val name: String,
    val email: String,
    val username: String,
    val address: Address,
    val phone: String,
    val website: String,
    val company: Company
)