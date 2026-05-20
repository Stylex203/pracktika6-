package com.example.kotlin_module6.domain.repository

import com.example.kotlin_module6.domain.model.NobelPrize

interface NobelRepository {
    suspend fun getPrizes(year: Int? = null, category: String? = null): List<NobelPrize>
}