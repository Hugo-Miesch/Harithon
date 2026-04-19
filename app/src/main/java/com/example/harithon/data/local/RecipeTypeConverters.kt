package com.example.harithon.data.local

import androidx.room.TypeConverter
import com.example.harithon.domain.model.RecipeComment
import org.json.JSONArray
import org.json.JSONObject

class RecipeTypeConverters {
    @TypeConverter
    fun fromStringList(items: List<String>): String {
        val jsonArray = JSONArray()
        items.forEach { jsonArray.put(it) }
        return jsonArray.toString()
    }

    @TypeConverter
    fun toStringList(value: String): List<String> {
        if (value.isBlank()) return emptyList()
        val jsonArray = JSONArray(value)
        return List(jsonArray.length()) { index -> jsonArray.getString(index) }
    }

    @TypeConverter
    fun fromComments(comments: List<RecipeComment>): String {
        val jsonArray = JSONArray()
        comments.forEach { comment ->
            jsonArray.put(
                JSONObject()
                    .put("author", comment.author)
                    .put("message", comment.message)
                    .put("rating", comment.rating)
            )
        }
        return jsonArray.toString()
    }

    @TypeConverter
    fun toComments(value: String): List<RecipeComment> {
        if (value.isBlank()) return emptyList()
        val jsonArray = JSONArray(value)
        return List(jsonArray.length()) { index ->
            val item = jsonArray.getJSONObject(index)
            RecipeComment(
                author = item.getString("author"),
                message = item.getString("message"),
                rating = item.getInt("rating")
            )
        }
    }
}
