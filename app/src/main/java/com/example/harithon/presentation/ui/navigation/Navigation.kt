package com.example.harithon.presentation.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.ui.Modifier
import com.example.harithon.presentation.ui.components.AppBottomNavigationBar
import com.example.harithon.presentation.ui.screen.account.AccountScreen
import com.example.harithon.presentation.ui.screen.account.MyRecipesScreen
import com.example.harithon.presentation.ui.screen.auth.LoginScreen
import com.example.harithon.presentation.ui.screen.auth.RegisterScreen
import com.example.harithon.presentation.ui.screen.dashboard.DashboardScreen
import com.example.harithon.presentation.ui.screen.detail.RecipeDetailScreen
import com.example.harithon.presentation.ui.screen.editor.RecipeEditorScreen
import com.example.harithon.presentation.ui.screen.explore.ExploreScreen
import com.example.harithon.presentation.ui.screen.search.SearchScreen
import com.example.harithon.presentation.viewmodel.CookingViewModel

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    viewModel: CookingViewModel
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    
    val bottomBarDestinations = listOf(
        Screen.Dashboard.route,
        Screen.Explore.route,
        Screen.MyRecipes.route
    )
    
    val showBottomBar = currentDestination?.route in bottomBarDestinations

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                AppBottomNavigationBar(
                    currentRoute = currentDestination?.route,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(Screen.Dashboard.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            NavHost(
                navController = navController,
                startDestination = Screen.Login.route
            ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLogin = { email, password ->
                    if (viewModel.login(email, password)) {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                },
                onRegisterClick = { navController.navigate(Screen.Register.route) }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onRegister = { name, email, password ->
                    if (viewModel.register(name, email, password)) {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Dashboard.route) {
            DashboardScreen(
                state = viewModel.uiState,
                user = viewModel.currentUser,
                onRecipeClick = { recipeId ->
                    viewModel.selectRecipe(recipeId)
                    navController.navigate("${Screen.RecipeDetail.route}/$recipeId")
                },
                onCreateRecipeClick = { navController.navigate("${Screen.RecipeEditor.route}/0") },
                onAccountClick = { navController.navigate(Screen.Account.route) },
                onSearchClick = { navController.navigate(Screen.Search.route) },
                onMyRecipesClick = { navController.navigate(Screen.MyRecipes.route) }
            )
        }

        composable(Screen.Search.route) {
            SearchScreen(
                onBackClick = { navController.popBackStack() },
                onRecipeClick = { recipeId ->
                    viewModel.selectRecipe(recipeId)
                    navController.navigate("${Screen.RecipeDetail.route}/$recipeId")
                },
                onSearch = { query -> viewModel.searchRecipes(query) }
            )
        }

        composable(Screen.Explore.route) {
            ExploreScreen(
                recipes = viewModel.uiState.recipes,
                onRecipeClick = { recipeId ->
                    viewModel.selectRecipe(recipeId)
                    navController.navigate("${Screen.RecipeDetail.route}/$recipeId")
                }
            )
        }

        composable(Screen.Account.route) {
            AccountScreen(
                user = viewModel.currentUser,
                history = viewModel.uiState.viewedHistory,
                onBackClick = { navController.popBackStack() },
                onMyRecipesClick = { navController.navigate(Screen.MyRecipes.route) },
                onRecipeClick = { recipeId ->
                    viewModel.selectRecipe(recipeId)
                    navController.navigate("${Screen.RecipeDetail.route}/$recipeId")
                }
            )
        }

        composable(Screen.MyRecipes.route) {
            val currentUser = viewModel.currentUser
            MyRecipesScreen(
                recipes = viewModel.uiState.recipes.filter { it.author == currentUser.name },
                onBackClick = { navController.popBackStack() },
                onRecipeClick = { recipeId ->
                    viewModel.selectRecipe(recipeId)
                    navController.navigate("${Screen.RecipeDetail.route}/$recipeId")
                },
                onEditClick = { recipeId ->
                    navController.navigate("${Screen.RecipeEditor.route}/$recipeId")
                },
                onDeleteClick = { recipeId ->
                    viewModel.deleteRecipe(recipeId)
                }
            )
        }

        composable(
            route = "${Screen.RecipeDetail.route}/{recipeId}",
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { entry ->
            val recipeId = entry.arguments?.getInt("recipeId") ?: return@composable
            RecipeDetailScreen(
                recipe = viewModel.uiState.selectedRecipe,
                onBackClick = { navController.popBackStack() },
                onEditClick = { navController.navigate("${Screen.RecipeEditor.route}/$recipeId") },
                onComment = { message, rating -> viewModel.addComment(recipeId, message, rating) }
            )
        }

        composable(
            route = "${Screen.RecipeEditor.route}/{recipeId}",
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { entry ->
            val recipeId = entry.arguments?.getInt("recipeId") ?: 0
            RecipeEditorScreen(
                recipe = viewModel.uiState.recipes.firstOrNull { it.id == recipeId },
                onBackClick = { navController.popBackStack() },
                onSave = { title, category, duration, difficulty, ingredients, steps ->
                    val saved = viewModel.saveRecipe(
                        id = recipeId,
                        title = title,
                        category = category,
                        duration = duration,
                        difficulty = difficulty,
                        ingredients = ingredients,
                        steps = steps
                    )
                    if (saved != null) {
                        navController.navigate("${Screen.RecipeDetail.route}/${saved.id}") {
                            popUpTo(Screen.Dashboard.route)
                        }
                    }
                }
            )
        }
            }
        }
    }
}
