package com.example.kotlin_module6.data.model

import kotlinx.serialization.Serializable

@Serializable
data class NobelPrizeDto(
    val awardYear: String,
    val category: CategoryDto,
    val laureates: List<LaureateDto>? = null
)

@Serializable
data class CategoryDto(
    val en: String
)