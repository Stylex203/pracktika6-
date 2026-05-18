package com.example.kotlin_module6.domain.usecase

import com.example.kotlin_module6.domain.repository.NobelRepository

class GetFavoritesUseCase(private val repository: NobelRepository) {
    suspend operator fun invoke() = repository.getFavorites()
}