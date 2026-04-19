package com.example.harithon.presentation.ui.screen.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.harithon.domain.model.User
import com.example.harithon.domain.usecase.state.RecipeStateUi
import com.example.harithon.presentation.ui.components.RecipeCard
import com.example.harithon.presentation.ui.components.SectionTitle

@Composable
fun DashboardScreen(
    state: RecipeStateUi,
    user: User,
    onRecipeClick: (Int) -> Unit,
    onCreateRecipeClick: () -> Unit,
    onAccountClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text("Bonjour ${user.name}", style = MaterialTheme.typography.headlineMedium)
                Text("Qu'est-ce qu'on cuisine aujourd'hui ?", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onCreateRecipeClick,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Faire une recette")
                    }
                    OutlinedButton(
                        onClick = onAccountClick,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Compte")
                    }
                }
            }
        }

        item {
            SectionTitle("Derniere recette consultee")
            Spacer(modifier = Modifier.height(8.dp))
            val lastRecipe = state.viewedHistory.firstOrNull()
            if (lastRecipe == null) {
                Text("Aucune recette consultee pour le moment.")
            } else {
                RecipeCard(recipe = lastRecipe, onClick = { onRecipeClick(lastRecipe.id) })
            }
        }

        item {
            SectionTitle("Les plus populaires")
        }

        items(state.popularRecipes) { recipe ->
            RecipeCard(recipe = recipe, onClick = { onRecipeClick(recipe.id) })
        }
    }
}
