package com.example.harithon.presentation.ui.screen.editor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.harithon.domain.model.Recipe

@Composable
fun RecipeEditorScreen(
    recipe: Recipe?,
    onBackClick: () -> Unit,
    onSave: (String, String, String, String, String, String) -> Unit
) {
    var title by remember(recipe?.id) { mutableStateOf(recipe?.title.orEmpty()) }
    var category by remember(recipe?.id) { mutableStateOf(recipe?.category.orEmpty()) }
    var duration by remember(recipe?.id) { mutableStateOf(recipe?.durationMinutes?.toString().orEmpty()) }
    var difficulty by remember(recipe?.id) { mutableStateOf(recipe?.difficulty ?: "Facile") }
    var ingredients by remember(recipe?.id) { mutableStateOf(recipe?.ingredients?.joinToString("\n").orEmpty()) }
    var steps by remember(recipe?.id) { mutableStateOf(recipe?.steps?.joinToString("\n").orEmpty()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = onBackClick) {
                Text("Retour")
            }
        }
        Text(
            text = if (recipe == null) "Faire une recette" else "Modifier la recette",
            style = MaterialTheme.typography.headlineMedium
        )
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Titre") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = category,
            onValueChange = { category = it },
            label = { Text("Categorie") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = duration,
            onValueChange = { duration = it },
            label = { Text("Duree en minutes") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = difficulty,
            onValueChange = { difficulty = it },
            label = { Text("Difficulte") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = ingredients,
            onValueChange = { ingredients = it },
            label = { Text("Ingredients, un par ligne") },
            minLines = 5,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = steps,
            onValueChange = { steps = it },
            label = { Text("Etapes, une par ligne") },
            minLines = 6,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = { onSave(title, category, duration, difficulty, ingredients, steps) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Enregistrer")
        }
    }
}
