package com.example.kotlin_module6.domain.repository

import com.example.kotlin_module6.domain.model.User

interface UserRepository {
    suspend fun getUsers(): List<User>
    suspend fun getUserById(id: Int): User
}