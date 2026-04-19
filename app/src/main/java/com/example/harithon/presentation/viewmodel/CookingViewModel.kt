package com.example.harithon.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.harithon.domain.model.Recipe
import com.example.harithon.domain.model.User
import com.example.harithon.domain.model.UserRating
import com.example.harithon.domain.usecase.AddRecipeCommentUseCase
import com.example.harithon.domain.usecase.DeleteRecipeRatingUseCase
import com.example.harithon.domain.usecase.DeleteRecipeUseCase
import com.example.harithon.domain.usecase.GetPopularRecipesUseCase
import com.example.harithon.domain.usecase.GetRecipeRatingsUseCase
import com.example.harithon.domain.usecase.GetRecipesUseCase
import com.example.harithon.domain.usecase.GetViewedHistoryUseCase
import com.example.harithon.domain.usecase.MarkRecipeViewedUseCase
import com.example.harithon.domain.usecase.SaveRecipeRatingUseCase
import com.example.harithon.domain.usecase.SaveRecipeUseCase
import com.example.harithon.domain.usecase.SearchRecipesUseCase
import com.example.harithon.domain.usecase.state.RecipeStateUi

class CookingViewModel(
    private val getRecipesUseCase: GetRecipesUseCase,
    private val getPopularRecipesUseCase: GetPopularRecipesUseCase,
    private val getViewedHistoryUseCase: GetViewedHistoryUseCase,
    private val saveRecipeUseCase: SaveRecipeUseCase,
    private val addRecipeCommentUseCase: AddRecipeCommentUseCase,
    private val markRecipeViewedUseCase: MarkRecipeViewedUseCase,
    private val searchRecipesUseCase: SearchRecipesUseCase,
    private val deleteRecipeUseCase: DeleteRecipeUseCase,
    private val getRecipeRatingsUseCase: GetRecipeRatingsUseCase,
    private val saveRecipeRatingUseCase: SaveRecipeRatingUseCase,
    private val deleteRecipeRatingUseCase: DeleteRecipeRatingUseCase
) : ViewModel() {
    var uiState by mutableStateOf(RecipeStateUi())
        private set

    var currentUser by mutableStateOf(
        User(
            name = "Luca",
            email = "luca@harithon.fr",
            createdRecipes = 2,
            favoriteCategory = "Dessert"
        )
    )
        private set

    init {
        refresh()
    }

    fun login(email: String, password: String): Boolean {
        if (email.isBlank() || password.isBlank()) return false
        currentUser = currentUser.copy(email = email)
        return true
    }

    fun register(name: String, email: String, password: String): Boolean {
        if (name.isBlank() || email.isBlank() || password.length < 4) return false
        currentUser = User(name = name, email = email, createdRecipes = 0, favoriteCategory = "A decouvrir")
        return true
    }

    fun selectRecipe(recipeId: Int) {
        markRecipeViewedUseCase(recipeId)
        refresh(selectedRecipeId = recipeId)
    }

    fun saveRecipe(
        id: Int,
        title: String,
        category: String,
        duration: String,
        difficulty: String,
        ingredients: String,
        steps: String
    ): Recipe? {
        if (title.isBlank() || ingredients.isBlank() || steps.isBlank()) return null

        val currentRecipe = uiState.recipes.firstOrNull { it.id == id }
        val recipe = Recipe(
            id = id,
            title = title.trim(),
            author = currentUser.name,
            category = category.ifBlank { "Maison" },
            durationMinutes = duration.toIntOrNull() ?: currentRecipe?.durationMinutes ?: 20,
            difficulty = difficulty.ifBlank { "Facile" },
            ingredients = ingredients.lines().map { it.trim() }.filter { it.isNotBlank() },
            steps = steps.lines().map { it.trim() }.filter { it.isNotBlank() },
            rating = currentRecipe?.rating ?: 0f,
            reviewsCount = currentRecipe?.reviewsCount ?: 0,
            views = currentRecipe?.views ?: 0,
            comments = currentRecipe?.comments ?: emptyList()
        )
        val savedRecipe = saveRecipeUseCase(recipe)
        currentUser = currentUser.copy(createdRecipes = currentUser.createdRecipes + if (id == 0) 1 else 0)
        refresh(selectedRecipeId = savedRecipe.id)
        return savedRecipe
    }

    fun addComment(recipeId: Int, message: String, rating: Int) {
        if (message.isBlank()) return
        addRecipeCommentUseCase(recipeId, currentUser.name, message.trim(), rating)
        refresh(selectedRecipeId = recipeId)
    }

    fun searchRecipes(query: String): List<Recipe> {
        return searchRecipesUseCase(query)
    }

    fun deleteRecipe(recipeId: Int) {
        deleteRecipeUseCase(recipeId)
        refresh()
    }

    fun getRecipeRatings(recipeId: Int): List<UserRating> {
        return getRecipeRatingsUseCase(recipeId)
    }

    fun saveRecipeRating(recipeId: Int, rating: Int, comment: String): UserRating {
        return saveRecipeRatingUseCase(recipeId, currentUser.name, rating, comment)
    }

    fun deleteRecipeRating(recipeId: Int) {
        deleteRecipeRatingUseCase(recipeId, currentUser.name)
    }

    private fun refresh(selectedRecipeId: Int? = uiState.selectedRecipe?.id) {
        val recipes = getRecipesUseCase()
        uiState = uiState.copy(
            recipes = recipes,
            popularRecipes = getPopularRecipesUseCase(),
            viewedHistory = getViewedHistoryUseCase(),
            selectedRecipe = selectedRecipeId?.let { id -> recipes.firstOrNull { it.id == id } }
        )
    }
}
