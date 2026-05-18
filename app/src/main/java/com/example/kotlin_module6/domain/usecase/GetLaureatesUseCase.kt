package com.example.kotlin_module6.domain.usecase

import com.example.kotlin_module6.domain.repository.NobelRepository

class GetLaureatesUseCase(private val repository: NobelRepository) {
    suspend operator fun invoke(year: Int, category: String) =
        repository.getLaureates(year, category)
}