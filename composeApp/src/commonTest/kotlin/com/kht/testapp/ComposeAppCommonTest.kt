package com.kht.testapp

import com.kht.testapp.data.Word
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class WordRepositoryTest {

    private val json = Json { ignoreUnknownKeys = true }

    private val sampleAnimalsJson = """
    [
      {"id":1,"text":"CAT","imagePath":"cat.png","audioPath":"cat.mp3","category":"animals","level":1},
      {"id":2,"text":"DOG","imagePath":"dog.png","audioPath":"dog.mp3","category":"animals","level":1},
      {"id":3,"text":"COW","imagePath":"cow.png","audioPath":"cow.mp3","category":"animals","level":1},
      {"id":4,"text":"HEN","imagePath":"hen.png","audioPath":"hen.mp3","category":"animals","level":1},
      {"id":5,"text":"PIG","imagePath":"pig.png","audioPath":"pig.mp3","category":"animals","level":1}
    ]
    """.trimIndent()

    @Test
    fun deserializesAnimalsJsonWith5Items() {
        val words = json.decodeFromString<List<Word>>(sampleAnimalsJson)
        assertEquals(5, words.size)
    }

    @Test
    fun firstWordIsCat() {
        val words = json.decodeFromString<List<Word>>(sampleAnimalsJson)
        val cat = words.first()
        assertEquals(1, cat.id)
        assertEquals("CAT", cat.text)
        assertEquals("cat.png", cat.imagePath)
        assertEquals("cat.mp3", cat.audioPath)
        assertEquals("animals", cat.category)
        assertEquals(1, cat.level)
    }

    @Test
    fun allWordsAreLevel1Animals() {
        val words = json.decodeFromString<List<Word>>(sampleAnimalsJson)
        assertTrue(words.all { it.level == 1 })
        assertTrue(words.all { it.category == "animals" })
    }

    @Test
    fun allWordsAre3Letters() {
        val words = json.decodeFromString<List<Word>>(sampleAnimalsJson)
        assertTrue(words.all { it.text.length == 3 })
    }

    @Test
    fun wordIdsAreUnique() {
        val words = json.decodeFromString<List<Word>>(sampleAnimalsJson)
        val ids = words.map { it.id }
        assertEquals(ids.distinct().size, ids.size)
    }
}