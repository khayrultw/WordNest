package com.kht.testapp.data

import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi
import wordnest.composeapp.generated.resources.Res

/**
 * Repository for loading word data from bundled JSON resources.
 */
class WordRepository {

    private val json = Json { ignoreUnknownKeys = true }

    /**
     * Loads all words for a given category from the bundled JSON file.
     *
     * @param category The category name (e.g. "animals", "food", "colors", "body", "home", "nature")
     * @return List of [Word] entries for the category
     */
    @OptIn(ExperimentalResourceApi::class)
    suspend fun getWordsByCategory(category: String): List<Word> {
        val bytes = Res.readBytes("files/words/$category.json")
        val jsonString = bytes.decodeToString()
        return json.decodeFromString<List<Word>>(jsonString)
    }

    /**
     * Loads all words across all categories.
     */
    @OptIn(ExperimentalResourceApi::class)
    suspend fun getAllWords(): List<Word> {
        val categories = listOf("animals", "food", "colors", "body", "home", "nature")
        return categories.flatMap { category ->
            try {
                getWordsByCategory(category)
            } catch (_: Exception) {
                emptyList()
            }
        }
    }
}

