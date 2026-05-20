package com.example.kotlin_module6.domain.usecase

import com.example.kotlin_module6.domain.model.User
import com.example.kotlin_module6.domain.repository.UserRepository

class GetUsersUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(): List<User> = repository.getUsers()
}

class GetUserByIdUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(id: Int): User = repository.getUserById(id)
}