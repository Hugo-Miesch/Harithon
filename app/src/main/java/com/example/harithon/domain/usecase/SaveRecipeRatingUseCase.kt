package com.example.harithon.domain.usecase

import com.example.harithon.domain.model.UserRating
import com.example.harithon.domain.repository.RecipeRepository

class SaveRecipeRatingUseCase(
    private val repository: RecipeRepository
) {
    operator fun invoke(recipeId: Int, userName: String, rating: Int, comment: String): UserRating {
        val userRating = UserRating(
            id = 0,
            recipeId = recipeId,
            userName = userName,
            rating = rating,
            comment = comment,
            createdAt = System.currentTimeMillis()
        )
        return repository.saveUserRating(userRating)
    }
}

