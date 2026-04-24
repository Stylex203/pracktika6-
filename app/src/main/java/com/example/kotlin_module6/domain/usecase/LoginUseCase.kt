package com.example.kotlin_module6.domain.usecase

import com.example.kotlin_module6.domain.repository.UserRepository

class LoginUseCase(
    private val repository: UserRepository
) {

    suspend operator fun invoke(
        username: String,
        password: String
    ) {
        repository.login(username, password)
    }
}