package com.example.harithon.domain.usecase

import com.example.harithon.domain.model.Recipe
import com.example.harithon.domain.repository.RecipeRepository

class SearchRecipesUseCase(
    private val repository: RecipeRepository
) {
    operator fun invoke(query: String): List<Recipe> {
        return if (query.isBlank()) emptyList() else repository.searchRecipes(query)
    }
}

