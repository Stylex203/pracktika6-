package com.example.kotlin_module6.domain.usecase

import com.example.kotlin_module6.domain.repository.UserRepository

class LogoutUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke() {
        repository.logout()
    }
}