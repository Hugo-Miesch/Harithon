package com.example.harithon.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface UserRatingDao {
    @Query("SELECT * FROM user_ratings WHERE recipeId = :recipeId ORDER BY createdAt DESC")
    fun getRatingsForRecipe(recipeId: Int): List<UserRatingEntity>

    @Query("SELECT * FROM user_ratings WHERE recipeId = :recipeId AND userName = :userName LIMIT 1")
    fun getUserRatingForRecipe(recipeId: Int, userName: String): UserRatingEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertRating(rating: UserRatingEntity): Long

    @Query("DELETE FROM user_ratings WHERE recipeId = :recipeId AND userName = :userName")
    fun deleteUserRating(recipeId: Int, userName: String)

    @Query("SELECT COUNT(*) FROM user_ratings WHERE recipeId = :recipeId")
    fun getRatingCountForRecipe(recipeId: Int): Int
}

