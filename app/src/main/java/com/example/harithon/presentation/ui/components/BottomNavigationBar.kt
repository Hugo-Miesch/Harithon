package com.example.harithon.presentation.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.harithon.presentation.ui.navigation.Screen

@Composable
fun AppBottomNavigationBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    NavigationBar {
        NavigationBarItem(
            selected = currentRoute == Screen.Dashboard.route,
            onClick = { onNavigate(Screen.Dashboard.route) },
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Accueil") }
        )

        NavigationBarItem(
            selected = currentRoute == Screen.Explore.route,
            onClick = { onNavigate(Screen.Explore.route) },
            icon = { Icon(Icons.Default.Search, contentDescription = null) },
            label = { Text("Parcourir") }
        )

        NavigationBarItem(
            selected = currentRoute == Screen.MyRecipes.route,
            onClick = { onNavigate(Screen.MyRecipes.route) },
            icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
            label = { Text("Mes recettes") }
        )
    }
}

