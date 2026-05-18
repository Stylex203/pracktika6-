package com.example.kotlin_module6.domain.usecase

import com.example.kotlin_module6.domain.repository.NobelRepository

class GetPrizesUseCase(private val repository: NobelRepository) {
    suspend operator fun invoke(year: Int? = null, category: String? = null) =
        repository.getPrizes(year, category)
}