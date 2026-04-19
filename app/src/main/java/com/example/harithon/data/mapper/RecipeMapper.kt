package com.example.harithon.data.mapper

import com.example.harithon.data.local.RecipeEntity
import com.example.harithon.domain.model.Recipe

fun Recipe.toEntity(): RecipeEntity {
    return RecipeEntity(
        id = id,
        title = title,
        author = author,
        category = category,
        durationMinutes = durationMinutes,
        difficulty = difficulty,
        ingredients = ingredients,
        steps = steps,
        rating = rating,
        reviewsCount = reviewsCount,
        views = views,
        comments = comments
    )
}

fun RecipeEntity.toDomain(): Recipe {
    return Recipe(
        id = id,
        title = title,
        author = author,
        category = category,
        durationMinutes = durationMinutes,
        difficulty = difficulty,
        ingredients = ingredients,
        steps = steps,
        rating = rating,
        reviewsCount = reviewsCount,
        views = views,
        comments = comments
    )
}
