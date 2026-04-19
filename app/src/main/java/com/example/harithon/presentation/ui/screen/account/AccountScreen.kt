package com.example.harithon.presentation.ui.screen.account

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.harithon.domain.model.Recipe
import com.example.harithon.domain.model.User
import com.example.harithon.presentation.ui.components.RecipeCard
import com.example.harithon.presentation.ui.components.SectionTitle

@Composable
fun AccountScreen(
    user: User,
    history: List<Recipe>,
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
            Column {
                OutlinedButton(onClick = onBackClick) {
                    Text("Retour")
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text("Mon compte", style = MaterialTheme.typography.headlineMedium)
                Text(user.name, style = MaterialTheme.typography.titleLarge)
                Text(user.email)
                Spacer(modifier = Modifier.height(12.dp))
                Text("Recettes creees: ${user.createdRecipes}")
                Text("Categorie preferee: ${user.favoriteCategory}")
            }
        }

        item {
            SectionTitle("Historique des recettes")
        }

        if (history.isEmpty()) {
            item {
                Text("Ton historique apparaitra ici apres consultation d'une recette.")
            }
        } else {
            items(history) { recipe ->
                RecipeCard(recipe = recipe, onClick = { onRecipeClick(recipe.id) })
            }
        }
    }
}
