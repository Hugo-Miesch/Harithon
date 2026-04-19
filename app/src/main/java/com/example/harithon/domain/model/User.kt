package com.example.harithon.domain.model

data class User(
    val name: String,
    val email: String,
    val createdRecipes: Int,
    val favoriteCategory: String
)
