package com.example.kotlin_module6.data.repository

import com.example.kotlin_module6.data.api.NobelApi
import com.example.kotlin_module6.domain.model.NobelPrize
import com.example.kotlin_module6.domain.repository.NobelRepository

class NobelRepositoryImpl(
    private val api: NobelApi
) : NobelRepository {

    override suspend fun getLaureates(
        year: String?,
        category: String?
    ): List<NobelPrize> {

        return api.getLaureates(year, category)
    }
}