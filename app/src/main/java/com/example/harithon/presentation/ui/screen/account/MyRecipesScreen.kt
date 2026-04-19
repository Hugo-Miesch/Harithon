package com.example.harithon.presentation.ui.screen.account

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.harithon.domain.model.Recipe
import com.example.harithon.presentation.ui.components.BackButton
import com.example.harithon.presentation.ui.components.EmptyState
import com.example.harithon.presentation.ui.components.RecipeCard
import com.example.harithon.presentation.ui.components.ScreenHeader

@Composable
fun MyRecipesScreen(
    recipes: List<Recipe>,
    onBackClick: () -> Unit,
    onRecipeClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ScreenHeader(
                title = "Mes recettes",
                subtitle = "Toutes les recettes que tu as ecrites.",
                action = { BackButton(onBackClick) }
            )
        }

        if (recipes.isEmpty()) {
            item {
                EmptyState(
                    title = "Aucune recette creee",
                    message = "Ajoute une recette depuis le dashboard pour la retrouver ici."
                )
            }
        } else {
            items(recipes) { recipe ->
                RecipeCard(recipe = recipe, onClick = { onRecipeClick(recipe.id) })
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
