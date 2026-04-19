package com.example.harithon.domain.usecase

import com.example.harithon.domain.repository.RecipeRepository

class AddRecipeCommentUseCase(private val repository: RecipeRepository) {
    operator fun invoke(recipeId: Int, author: String, message: String, rating: Int) =
        repository.addComment(recipeId, author, message, rating)
}
