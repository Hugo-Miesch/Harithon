package com.example.harithon.domain.usecase

import com.example.harithon.domain.repository.RecipeRepository

class DeleteRecipeUseCase(
    private val repository: RecipeRepository
) {
    operator fun invoke(recipeId: Int) {
        repository.deleteRecipe(recipeId)
    }
}

