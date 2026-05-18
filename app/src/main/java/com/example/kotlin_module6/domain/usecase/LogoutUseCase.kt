package com.example.kotlin_module6.domain.usecase

import com.example.kotlin_module6.domain.repository.AuthRepository

class LogoutUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke() = repository.logout()
}