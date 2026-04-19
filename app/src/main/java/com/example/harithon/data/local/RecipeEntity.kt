package com.example.harithon.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.harithon.domain.model.RecipeComment

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val author: String,
    val category: String,
    val durationMinutes: Int,
    val difficulty: String,
    val ingredients: List<String>,
    val steps: List<String>,
    val rating: Float,
    val reviewsCount: Int,
    val views: Int,
    val comments: List<RecipeComment>
)
