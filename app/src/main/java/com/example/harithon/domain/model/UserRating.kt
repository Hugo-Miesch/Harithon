package com.example.harithon.domain.model

data class UserRating(
    val id: Int,
    val recipeId: Int,
    val userName: String,
    val rating: Int,
    val comment: String,
    val createdAt: Long
)

