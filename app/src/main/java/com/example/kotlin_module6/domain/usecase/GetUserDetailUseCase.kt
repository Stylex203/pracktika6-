package com.example.kotlin_module6.domain.usecase

import com.example.kotlin_module6.domain.model.User
import com.example.kotlin_module6.domain.repository.UserRepository

class GetUserDetailUseCase(
    private val repository: UserRepository
) {

    suspend operator fun invoke(id: Int): User {
        return repository.getUserDetail(id)
    }
}