package com.example.harithon.domain.usecase.state

import com.example.harithon.domain.model.Recipe

data class RecipeStateUi(
    val recipes: List<Recipe> = emptyList(),
    val popularRecipes: List<Recipe> = emptyList(),
    val viewedHistory: List<Recipe> = emptyList(),
    val selectedRecipe: Recipe? = null
)
