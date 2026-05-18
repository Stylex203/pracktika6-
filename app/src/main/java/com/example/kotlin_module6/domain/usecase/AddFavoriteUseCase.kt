package com.example.kotlin_module6.domain.usecase

import com.example.kotlin_module6.domain.repository.NobelRepository

class AddFavoriteUseCase(private val repository: NobelRepository) {
    suspend operator fun invoke(prizeId: Int) = repository.addFavorite(prizeId)
}