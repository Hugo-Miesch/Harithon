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
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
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
import com.example.harithon.presentation.ui.components.BackButton
import com.example.harithon.presentation.ui.components.ScreenHeader

@Suppress("DEPRECATION")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeEditorScreen(
    recipe: Recipe?,
    onBackClick: () -> Unit,
    onSave: (String, String, String, String, String, String) -> Unit
) {
    val categories = listOf("Non categorise", "Italien", "Street food", "Dessert", "Plat principal", "Entree", "Vegetarien")
    val difficulties = listOf("Facile", "Moyen", "Difficile", "Harinsane")

    var title by remember(recipe?.id) { mutableStateOf(recipe?.title.orEmpty()) }
    var category by remember(recipe?.id) { mutableStateOf(recipe?.category ?: categories.first()) }
    var duration by remember(recipe?.id) { mutableStateOf(recipe?.durationMinutes?.toString().orEmpty()) }
    var difficulty by remember(recipe?.id) { mutableStateOf(recipe?.difficulty ?: "Facile") }
    var ingredients by remember(recipe?.id) { mutableStateOf(recipe?.ingredients?.joinToString("\n").orEmpty()) }
    var steps by remember(recipe?.id) { mutableStateOf(recipe?.steps?.joinToString("\n").orEmpty()) }
    var error by remember(recipe?.id) { mutableStateOf<String?>(null) }
    var isCategoryExpanded by remember { mutableStateOf(false) }
    var isDifficultyExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ScreenHeader(
            title = if (recipe == null) "Faire une recette" else "Modifier la recette",
            subtitle = "Renseigne les ingredients et les etapes clairement.",
            action = { BackButton(onBackClick) }
        )
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                        error = null
                    },
                    label = { Text("Titre") },
                    isError = error != null && title.isBlank(),
                    modifier = Modifier.fillMaxWidth()
                )
                ExposedDropdownMenuBox(
                    expanded = isCategoryExpanded,
                    onExpandedChange = { isCategoryExpanded = !isCategoryExpanded }
                ) {
                    OutlinedTextField(
                        value = category,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Categorie") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = isCategoryExpanded)
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = isCategoryExpanded,
                        onDismissRequest = { isCategoryExpanded = false }
                    ) {
                        categories.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    category = option
                                    isCategoryExpanded = false
                                }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = duration,
                    onValueChange = { duration = it },
                    label = { Text("Duree en minutes") },
                    modifier = Modifier.fillMaxWidth()
                )
                ExposedDropdownMenuBox(
                    expanded = isDifficultyExpanded,
                    onExpandedChange = { isDifficultyExpanded = !isDifficultyExpanded }
                ) {
                    OutlinedTextField(
                        value = difficulty,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Difficulte") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = isDifficultyExpanded)
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = isDifficultyExpanded,
                        onDismissRequest = { isDifficultyExpanded = false }
                    ) {
                        difficulties.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    difficulty = option
                                    isDifficultyExpanded = false
                                }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = ingredients,
                    onValueChange = {
                        ingredients = it
                        error = null
                    },
                    label = { Text("Ingredients, un par ligne") },
                    minLines = 5,
                    isError = error != null && ingredients.isBlank(),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = steps,
                    onValueChange = {
                        steps = it
                        error = null
                    },
                    label = { Text("Etapes, une par ligne") },
                    minLines = 6,
                    isError = error != null && steps.isBlank(),
                    modifier = Modifier.fillMaxWidth()
                )
                if (error != null) {
                    Text(error.orEmpty(), color = MaterialTheme.colorScheme.error)
                }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Button(
            onClick = {
                error = when {
                    title.isBlank() -> "Le titre est obligatoire."
                    ingredients.isBlank() -> "Ajoute au moins un ingredient."
                    steps.isBlank() -> "Ajoute au moins une etape."
                    else -> null
                }
                if (error == null) {
                    onSave(title, category, duration, difficulty, ingredients, steps)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Enregistrer")
        }
    }
}
