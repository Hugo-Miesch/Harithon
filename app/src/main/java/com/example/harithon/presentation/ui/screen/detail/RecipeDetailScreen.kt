package com.example.harithon.presentation.ui.screen.detail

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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.harithon.domain.model.Recipe
import com.example.harithon.presentation.ui.components.SectionTitle

@Composable
fun RecipeDetailScreen(
    recipe: Recipe?,
    onBackClick: () -> Unit,
    onEditClick: () -> Unit,
    onComment: (String, Int) -> Unit
) {
    if (recipe == null) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("Recette introuvable")
            OutlinedButton(onClick = onBackClick) { Text("Retour") }
        }
        return
    }

    var comment by remember(recipe.id) { mutableStateOf("") }
    var rating by remember(recipe.id) { mutableFloatStateOf(5f) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onBackClick) { Text("Retour") }
                Button(onClick = onEditClick) { Text("Modifier") }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(recipe.title, style = MaterialTheme.typography.headlineMedium)
            Text("Par ${recipe.author}")
            Text("${recipe.category} - ${recipe.durationMinutes} min - ${recipe.difficulty}")
            Text("Note ${"%.1f".format(recipe.rating)}/5 avec ${recipe.reviewsCount} avis")
        }

        item {
            SectionTitle("Ingredients")
            recipe.ingredients.forEach { ingredient ->
                Text("- $ingredient")
            }
        }

        item {
            SectionTitle("Preparation")
            recipe.steps.forEachIndexed { index, step ->
                Text("${index + 1}. $step")
            }
        }

        item {
            SectionTitle("Ajouter un commentaire")
            OutlinedTextField(
                value = comment,
                onValueChange = { comment = it },
                label = { Text("Ton commentaire") },
                modifier = Modifier.fillMaxWidth()
            )
            Text("Note: ${rating.toInt()}/5")
            Slider(
                value = rating,
                onValueChange = { rating = it },
                valueRange = 1f..5f,
                steps = 3
            )
            Button(
                onClick = {
                    onComment(comment, rating.toInt())
                    comment = ""
                    rating = 5f
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Publier")
            }
        }

        item {
            SectionTitle("Commentaires")
        }

        items(recipe.comments) { item ->
            Column {
                Text("${item.author} - ${item.rating}/5", style = MaterialTheme.typography.titleMedium)
                Text(item.message)
            }
        }
    }
}
