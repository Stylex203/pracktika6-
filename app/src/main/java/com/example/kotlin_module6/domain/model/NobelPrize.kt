package com.example.kotlin_module6.domain.model

data class NobelPrize(
    val year: String,
    val category: String,
    val laureates: List<Laureate>,
    val motivation: String
)