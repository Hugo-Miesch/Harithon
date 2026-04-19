package com.example.harithon.presentation.ui.screen.explore

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.harithon.domain.model.Recipe
import com.example.harithon.presentation.ui.components.EmptyState
import com.example.harithon.presentation.ui.components.RecipeCard

@Composable
fun ExploreScreen(
    recipes: List<Recipe>,
    onRecipeClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Parcourir les recettes", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Decouvre toutes les recettes disponibles",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        if (recipes.isEmpty()) {
            item {
                EmptyState(
                    title = "Aucune recette",
                    message = "Il n'y a pas de recettes disponibles."
                )
            }
        } else {
            items(recipes) { recipe ->
                RecipeCard(
                    recipe = recipe,
                    onClick = { onRecipeClick(recipe.id) }
                )
            }
        }

        item {
            androidx.compose.foundation.layout.Spacer(
                modifier = Modifier.padding(bottom = 80.dp)
            )
        }
    }
}

