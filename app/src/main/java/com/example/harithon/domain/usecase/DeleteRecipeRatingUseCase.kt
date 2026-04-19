package com.example.harithon.domain.usecase

import com.example.harithon.domain.repository.RecipeRepository

class DeleteRecipeRatingUseCase(
    private val repository: RecipeRepository
) {
    operator fun invoke(recipeId: Int, userName: String) {
        repository.deleteUserRating(recipeId, userName)
    }
}

