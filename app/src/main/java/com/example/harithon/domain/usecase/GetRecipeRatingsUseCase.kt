package com.example.harithon.domain.usecase

import com.example.harithon.domain.model.UserRating
import com.example.harithon.domain.repository.RecipeRepository

class GetRecipeRatingsUseCase(
    private val repository: RecipeRepository
) {
    operator fun invoke(recipeId: Int): List<UserRating> {
        return repository.getRatingsForRecipe(recipeId)
    }
}

