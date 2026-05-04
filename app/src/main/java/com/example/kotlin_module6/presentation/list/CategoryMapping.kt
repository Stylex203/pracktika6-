package com.example.kotlin_module6.presentation.list

object CategoryMapping {
    private val categoryToCode = mapOf(
        "physics" to "phy",
        "chemistry" to "che",
        "literature" to "lit",
        "peace" to "pea",
        "medicine" to "med",
        "economics" to "eco"
    )

    fun getCode(displayName: String): String? = categoryToCode[displayName.lowercase()]
    fun getDisplayCategories(): List<String> = categoryToCode.keys.toList()
}