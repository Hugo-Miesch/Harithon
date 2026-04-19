package com.example.harithon.presentation.ui.screen.detail

import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.harithon.domain.model.Recipe
import com.example.harithon.presentation.ui.components.EmptyState
import com.example.harithon.presentation.ui.components.InfoPill
import com.example.harithon.presentation.ui.components.ScreenHeader
import com.example.harithon.presentation.ui.components.SectionTitle
import com.example.harithon.presentation.ui.theme.Lemon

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
            BackArrowButton(onBackClick)
        }
        return
    }

    var comment by remember(recipe.id) { mutableStateOf("") }
    var rating by remember(recipe.id) { mutableIntStateOf(5) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ScreenHeader(
                title = recipe.title,
                subtitle = "Par ${recipe.author}",
                action = { BackArrowButton(onBackClick) }
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                InfoPill(recipe.category)
                InfoPill("${recipe.durationMinutes} min")
                InfoPill(recipe.difficulty)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Note ${"%.1f".format(recipe.rating)}/5")
                    Text("${recipe.reviewsCount} avis")
                    Text("${recipe.views} vues")
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = onEditClick, modifier = Modifier.fillMaxWidth()) {
                Text("Modifier la recette")
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SectionTitle("Ingredients")
                    Spacer(modifier = Modifier.height(8.dp))
                    recipe.ingredients.forEach { ingredient ->
                        Text("- $ingredient")
                    }
                }
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SectionTitle("Preparation")
                    Spacer(modifier = Modifier.height(8.dp))
                    recipe.steps.forEachIndexed { index, step ->
                        Text("${index + 1}. $step")
                    }
                }
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SectionTitle("Ajouter un commentaire")
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = comment,
                        onValueChange = { comment = it },
                        label = { Text("Ton commentaire") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Ta note")
                    StarRatingSelector(
                        rating = rating,
                        onRatingChange = { rating = it }
                    )
                    Button(
                        onClick = {
                            onComment(comment, rating)
                            comment = ""
                            rating = 5
                        },
                        enabled = comment.isNotBlank(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Publier")
                    }
                }
            }
        }

        item {
            SectionTitle("Commentaires")
        }

        if (recipe.comments.isEmpty()) {
            item {
                EmptyState(
                    title = "Aucun commentaire",
                    message = "Sois le premier a donner ton avis."
                )
            }
        } else {
            items(recipe.comments) { item ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("${item.author} - ${item.rating}/5", style = MaterialTheme.typography.titleMedium)
                        Text(item.message)
                    }
                }
            }
        }
    }
}

@Composable
private fun BackArrowButton(onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Retour"
        )
    }
}

@Composable
private fun StarRatingSelector(
    rating: Int,
    onRatingChange: (Int) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        (1..5).forEach { star ->
            Text(
                text = if (star <= rating) "★" else "☆",
                modifier = Modifier
                    .clickable { onRatingChange(star) }
                    .padding(vertical = 8.dp),
                color = if (star <= rating) Lemon else Color.Gray,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineSmall
            )
        }
        Text(
            text = "$rating/5",
            modifier = Modifier.padding(start = 8.dp),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
