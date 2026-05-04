package com.example.kotlin_module6.data.api

import com.example.kotlin_module6.domain.model.NobelPrize
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*

class NobelApi(private val client: HttpClient) {
    private val baseUrl = "http://10.0.2.2:8080"

    suspend fun getLaureates(
        year: String?,
        category: String?
    ): List<NobelPrize> {

        return client.get("$baseUrl/prizes") {

            year?.let { parameter("year", it) }
            category?.let { parameter("category", it) }

        }.body()
    }
}