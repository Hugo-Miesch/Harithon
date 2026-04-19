package com.example.harithon.domain.model

data class Recipe(
    val id: Int,
    val title: String,
    val author: String,
    val category: String,
    val durationMinutes: Int,
    val difficulty: String,
    val ingredients: List<String>,
    val steps: List<String>,
    val rating: Float,
    val reviewsCount: Int,
    val views: Int,
    val comments: List<RecipeComment>
)

data class RecipeComment(
    val author: String,
    val message: String,
    val rating: Int
)
