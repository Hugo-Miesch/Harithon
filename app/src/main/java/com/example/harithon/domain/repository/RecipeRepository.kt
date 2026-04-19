package com.example.harithon.domain.repository

import com.example.harithon.domain.model.Recipe

interface RecipeRepository {
    fun getRecipes(): List<Recipe>
    fun getViewedHistory(): List<Recipe>
    fun saveRecipe(recipe: Recipe): Recipe
    fun addComment(recipeId: Int, author: String, message: String, rating: Int): Recipe?
    fun markRecipeViewed(recipeId: Int)
    fun searchRecipes(query: String): List<Recipe>
    fun deleteRecipe(recipeId: Int)
}
