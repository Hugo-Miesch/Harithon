package com.example.harithon.domain.usecase

import com.example.harithon.domain.repository.RecipeRepository

class MarkRecipeViewedUseCase(private val repository: RecipeRepository) {
    operator fun invoke(recipeId: Int) = repository.markRecipeViewed(recipeId)
}
