package com.example.harithon.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface RecipeDao {
    @Query("SELECT * FROM recipes ORDER BY id DESC")
    fun getRecipes(): List<RecipeEntity>

    @Query(
        """
        SELECT recipes.* FROM recipes
        INNER JOIN viewed_recipes ON recipes.id = viewed_recipes.recipeId
        ORDER BY viewed_recipes.viewedAt DESC
        """
    )
    fun getViewedHistory(): List<RecipeEntity>

    @Query("SELECT COUNT(*) FROM recipes")
    fun getRecipeCount(): Int

    @Insert
    fun insertRecipe(recipe: RecipeEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertRecipes(recipes: List<RecipeEntity>)

    @Update
    fun updateRecipe(recipe: RecipeEntity)

    @Query("UPDATE recipes SET views = views + 1 WHERE id = :recipeId")
    fun incrementViews(recipeId: Int)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun upsertViewedRecipe(viewedRecipe: ViewedRecipeEntity)

    @Query("SELECT * FROM recipes WHERE title LIKE '%' || :query || '%' OR category LIKE '%' || :query || '%' OR author LIKE '%' || :query || '%'")
    fun searchRecipes(query: String): List<RecipeEntity>

    @Query("DELETE FROM recipes WHERE id = :recipeId")
    fun deleteRecipe(recipeId: Int)
}
