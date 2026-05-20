package com.example.kotlin_module6.domain.repository

import com.example.kotlin_module6.data.mapper.toDomain
import com.example.kotlin_module6.data.remote.api.DummyJsonApi
import com.example.kotlin_module6.domain.model.User

class UserRepositoryImpl(
    private val api: DummyJsonApi,
    private val authRepository: AuthRepository
) : UserRepository {

    private suspend fun token() =
        authRepository.getToken() ?: error("Не авторизован")

    override suspend fun getUsers(): List<User> =
        api.getUsers(token()).map { it.toDomain() }

    override suspend fun getUserById(id: Int): User =
        api.getUserById(id, token()).toDomain()
}