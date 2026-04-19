package com.example.harithon.data.repository

import com.example.harithon.data.datasource.mocks.RecipeDataMocks
import com.example.harithon.data.local.RecipeDao
import com.example.harithon.data.local.ViewedRecipeEntity
import com.example.harithon.data.mapper.toDomain
import com.example.harithon.data.mapper.toEntity
import com.example.harithon.domain.model.Recipe
import com.example.harithon.domain.model.RecipeComment
import com.example.harithon.domain.repository.RecipeRepository

class RecipeRepositoryImpl(
    private val recipeDao: RecipeDao
) : RecipeRepository {
    init {
        seedDatabaseIfNeeded()
    }

    override fun getRecipes(): List<Recipe> {
        return recipeDao.getRecipes().map { it.toDomain() }
    }

    override fun getViewedHistory(): List<Recipe> {
        return recipeDao.getViewedHistory().map { it.toDomain() }
    }

    override fun saveRecipe(recipe: Recipe): Recipe {
        return if (recipe.id == 0) {
            val newId = recipeDao.insertRecipe(recipe.toEntity()).toInt()
            recipe.copy(id = newId)
        } else {
            recipeDao.updateRecipe(recipe.toEntity())
            recipe
        }
    }

    override fun addComment(recipeId: Int, author: String, message: String, rating: Int): Recipe? {
        val recipe = getRecipes().firstOrNull { it.id == recipeId } ?: return null

        val newComment = RecipeComment(author, message, rating)
        val newReviewsCount = recipe.reviewsCount + 1
        val newRating = ((recipe.rating * recipe.reviewsCount) + rating) / newReviewsCount
        val updated = recipe.copy(
            rating = newRating,
            reviewsCount = newReviewsCount,
            comments = recipe.comments + newComment
        )
        recipeDao.updateRecipe(updated.toEntity())
        return updated
    }

    override fun markRecipeViewed(recipeId: Int) {
        recipeDao.incrementViews(recipeId)
        recipeDao.upsertViewedRecipe(
            ViewedRecipeEntity(
                recipeId = recipeId,
                viewedAt = System.currentTimeMillis()
            )
        )
    }

    override fun searchRecipes(query: String): List<Recipe> {
        return recipeDao.searchRecipes(query).map { it.toDomain() }
    }

    override fun deleteRecipe(recipeId: Int) {
        recipeDao.deleteRecipe(recipeId)
    }

    private fun seedDatabaseIfNeeded() {
        if (recipeDao.getRecipeCount() == 0) {
            recipeDao.insertRecipes(RecipeDataMocks.recipes.map { it.toEntity() })
        }
    }
}
