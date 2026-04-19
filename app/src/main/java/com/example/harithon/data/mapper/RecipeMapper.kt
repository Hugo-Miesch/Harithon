package com.example.harithon.data.mapper

import com.example.harithon.data.local.RecipeEntity
import com.example.harithon.data.local.UserRatingEntity
import com.example.harithon.domain.model.Recipe
import com.example.harithon.domain.model.UserRating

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

fun UserRating.toEntity(): UserRatingEntity {
    return UserRatingEntity(
        id = id,
        recipeId = recipeId,
        userName = userName,
        rating = rating,
        comment = comment,
        createdAt = createdAt
    )
}

fun UserRatingEntity.toDomain(): UserRating {
    return UserRating(
        id = id,
        recipeId = recipeId,
        userName = userName,
        rating = rating,
        comment = comment,
        createdAt = createdAt
    )
}
