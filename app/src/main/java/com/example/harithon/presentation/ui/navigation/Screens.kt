package com.example.harithon.presentation.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Dashboard : Screen("dashboard")
    object Explore : Screen("explore")
    object Account : Screen("account")
    object MyRecipes : Screen("my_recipes")
    object RecipeDetail : Screen("recipe_detail")
    object RecipeEditor : Screen("recipe_editor")
    object Search : Screen("search")
}
