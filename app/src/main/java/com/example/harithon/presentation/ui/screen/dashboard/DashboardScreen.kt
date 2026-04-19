package com.example.harithon.presentation.ui.screen.dashboard

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.harithon.domain.model.User
import com.example.harithon.domain.usecase.state.RecipeStateUi
import com.example.harithon.presentation.ui.components.EmptyState
import com.example.harithon.presentation.ui.components.RecipeCard
import com.example.harithon.presentation.ui.components.SectionTitle

@Composable
fun DashboardScreen(
    state: RecipeStateUi,
    user: User,
    onRecipeClick: (Int) -> Unit,
    onCreateRecipeClick: () -> Unit,
    onAccountClick: () -> Unit,
    onSearchClick: () -> Unit = {}
) {
    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onCreateRecipeClick,
                icon = {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null
                    )
                },
                text = { Text("Ajouter une recette") }
            )
        }
    ) { contentPadding ->
        DashboardContent(
            state = state,
            user = user,
            contentPadding = contentPadding,
            onRecipeClick = onRecipeClick,
            onAccountClick = onAccountClick,
            onSearchClick = onSearchClick
        )
    }
}

@Composable
private fun DashboardContent(
    state: RecipeStateUi,
    user: User,
    contentPadding: PaddingValues,
    onRecipeClick: (Int) -> Unit,
    onAccountClick: () -> Unit,
    onSearchClick: () -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    ProfileShortcut(user = user, onClick = onAccountClick)
                    Spacer(modifier = Modifier.height(18.dp))
                    Text("Bonjour ${user.name}", style = MaterialTheme.typography.headlineMedium)
                    Text(
                        "Qu'est-ce qu'on cuisine aujourd'hui ?",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
                IconButton(onClick = onSearchClick) {
                    Icon(Icons.Default.Search, contentDescription = null)
                }
            }
        }

        item {
            SectionTitle("Derniere recette consultee")
            Spacer(modifier = Modifier.height(8.dp))
            val lastRecipe = state.viewedHistory.firstOrNull()
            if (lastRecipe == null) {
                EmptyState(
                    title = "Aucune consultation",
                    message = "Ouvre une recette populaire pour remplir ton historique."
                )
            } else {
                RecipeCard(recipe = lastRecipe, onClick = { onRecipeClick(lastRecipe.id) })
            }
        }

        item {
            SectionTitle("Les plus populaires")
        }

        items(state.popularRecipes.withIndex().toList()) { indexedRecipe ->
            RecipeCard(
                recipe = indexedRecipe.value,
                rank = indexedRecipe.index + 1,
                onClick = { onRecipeClick(indexedRecipe.value.id) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(72.dp))
        }
    }
}

@Composable
private fun ProfileShortcut(
    user: User,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            modifier = Modifier.size(48.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = user.name.firstOrNull()?.uppercase().orEmpty(),
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
        Column {
            Text(
                text = user.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Voir mon compte",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
