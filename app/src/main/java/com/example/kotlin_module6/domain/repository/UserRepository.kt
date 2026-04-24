package com.example.kotlin_module6.domain.repository

import com.example.kotlin_module6.domain.model.User

interface UserRepository {

    suspend fun login(username: String, password: String): String

    suspend fun getUsers(): List<User>

    suspend fun getUserDetail(id: Int): User

    suspend fun logout()
}