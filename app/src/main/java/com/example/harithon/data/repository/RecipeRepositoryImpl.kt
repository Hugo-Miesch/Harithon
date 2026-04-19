package com.example.harithon.data.repository

import com.example.harithon.data.datasource.mocks.RecipeDataMocks
import com.example.harithon.domain.model.Recipe
import com.example.harithon.domain.model.RecipeComment
import com.example.harithon.domain.repository.RecipeRepository

class RecipeRepositoryImpl : RecipeRepository {
    private val recipes = RecipeDataMocks.recipes.toMutableList()

    override fun getRecipes(): List<Recipe> = recipes

    override fun saveRecipe(recipe: Recipe): Recipe {
        val existingIndex = recipes.indexOfFirst { it.id == recipe.id }
        val savedRecipe = if (recipe.id == 0) {
            recipe.copy(id = (recipes.maxOfOrNull { it.id } ?: 0) + 1)
        } else {
            recipe
        }

        if (existingIndex >= 0) {
            recipes[existingIndex] = savedRecipe
        } else {
            recipes.add(0, savedRecipe)
        }
        return savedRecipe
    }

    override fun addComment(recipeId: Int, author: String, message: String, rating: Int): Recipe? {
        val index = recipes.indexOfFirst { it.id == recipeId }
        if (index == -1) return null

        val recipe = recipes[index]
        val newComment = RecipeComment(author, message, rating)
        val newReviewsCount = recipe.reviewsCount + 1
        val newRating = ((recipe.rating * recipe.reviewsCount) + rating) / newReviewsCount
        val updated = recipe.copy(
            rating = newRating,
            reviewsCount = newReviewsCount,
            comments = recipe.comments + newComment
        )
        recipes[index] = updated
        return updated
    }
}
