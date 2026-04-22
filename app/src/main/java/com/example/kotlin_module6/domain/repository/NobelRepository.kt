package com.example.kotlin_module6.domain.repository

import com.example.kotlin_module6.domain.model.NobelPrize

interface NobelRepository {
    suspend fun getLaureates(year: String?, category: String?): List<NobelPrize>
}