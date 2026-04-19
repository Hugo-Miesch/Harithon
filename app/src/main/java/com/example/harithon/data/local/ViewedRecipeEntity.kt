package com.example.harithon.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "viewed_recipes")
data class ViewedRecipeEntity(
    @PrimaryKey
    val recipeId: Int,
    val viewedAt: Long
)
