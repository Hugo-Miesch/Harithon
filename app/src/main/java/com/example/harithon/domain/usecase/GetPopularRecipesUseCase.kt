package com.example.harithon.domain.usecase

import com.example.harithon.domain.repository.RecipeRepository

class GetPopularRecipesUseCase(private val repository: RecipeRepository) {
    operator fun invoke() = repository.getRecipes().sortedByDescending { it.views + it.reviewsCount * 10 }
}
