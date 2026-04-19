package com.example.harithon.domain.repository

import com.example.harithon.domain.model.Recipe
import com.example.harithon.domain.model.UserRating

interface RecipeRepository {
    fun getRecipes(): List<Recipe>
    fun getViewedHistory(): List<Recipe>
    fun saveRecipe(recipe: Recipe): Recipe
    fun addComment(recipeId: Int, author: String, message: String, rating: Int): Recipe?
    fun markRecipeViewed(recipeId: Int)
    fun searchRecipes(query: String): List<Recipe>
    fun deleteRecipe(recipeId: Int)
    fun getRatingsForRecipe(recipeId: Int): List<UserRating>
    fun getUserRatingForRecipe(recipeId: Int, userName: String): UserRating?
    fun saveUserRating(rating: UserRating): UserRating
    fun deleteUserRating(recipeId: Int, userName: String)
}
