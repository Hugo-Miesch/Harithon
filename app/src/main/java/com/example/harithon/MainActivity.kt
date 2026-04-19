package com.example.harithon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.harithon.data.local.AppDatabase
import com.example.harithon.data.repository.RecipeRepositoryImpl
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
import com.example.harithon.presentation.ui.navigation.AppNavigation
import com.example.harithon.presentation.ui.theme.HarithonTheme
import com.example.harithon.presentation.viewmodel.CookingViewModel

class MainActivity : ComponentActivity() {
    private lateinit var viewModel: CookingViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        injectDependencies()
        setContent {
            HarithonTheme {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(HarithonThemeColor.background)
                ) {
                    AppNavigation(viewModel = viewModel)
                }
            }
        }
    }

    private fun injectDependencies() {
        val database = AppDatabase.getInstance(this)
        val repository = RecipeRepositoryImpl(
            recipeDao = database.recipeDao(),
            userRatingDao = database.userRatingDao()
        )
        viewModel = CookingViewModel(
            getRecipesUseCase = GetRecipesUseCase(repository),
            getPopularRecipesUseCase = GetPopularRecipesUseCase(repository),
            getViewedHistoryUseCase = GetViewedHistoryUseCase(repository),
            saveRecipeUseCase = SaveRecipeUseCase(repository),
            addRecipeCommentUseCase = AddRecipeCommentUseCase(repository),
            markRecipeViewedUseCase = MarkRecipeViewedUseCase(repository),
            searchRecipesUseCase = SearchRecipesUseCase(repository),
            deleteRecipeUseCase = DeleteRecipeUseCase(repository),
            getRecipeRatingsUseCase = GetRecipeRatingsUseCase(repository),
            saveRecipeRatingUseCase = SaveRecipeRatingUseCase(repository),
            deleteRecipeRatingUseCase = DeleteRecipeRatingUseCase(repository)
        )
    }
}

private object HarithonThemeColor {
    val background = com.example.harithon.presentation.ui.theme.Paper
}
