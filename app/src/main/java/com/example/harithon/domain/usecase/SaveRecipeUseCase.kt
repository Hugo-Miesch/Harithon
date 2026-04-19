package com.example.harithon.domain.usecase

import com.example.harithon.domain.model.Recipe
import com.example.harithon.domain.repository.RecipeRepository

class SaveRecipeUseCase(private val repository: RecipeRepository) {
    operator fun invoke(recipe: Recipe) = repository.saveRecipe(recipe)
}
