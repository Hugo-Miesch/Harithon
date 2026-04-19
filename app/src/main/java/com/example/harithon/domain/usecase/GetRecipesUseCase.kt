package com.example.harithon.domain.usecase

import com.example.harithon.domain.repository.RecipeRepository

class GetRecipesUseCase(private val repository: RecipeRepository) {
    operator fun invoke() = repository.getRecipes()
}
