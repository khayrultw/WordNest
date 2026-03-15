package com.kht.testapp

import com.kht.testapp.domain.GameEngine
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class GameEngineTest {

    private val engine = GameEngine()

    // === shuffleLetters tests ===

    @Test
    fun shuffleReturnsCorrectNumberOfTiles() {
        val tiles = engine.shuffleLetters("CAT", level = 1)
        assertEquals(3, tiles.size)
    }

    @Test
    fun shuffleContainsAllOriginalLetters() {
        val tiles = engine.shuffleLetters("DOG", level = 1)
        val letters = tiles.map { it.letter }.sorted()
        assertEquals(listOf('D', 'G', 'O'), letters)
    }

    @Test
    fun shuffleNeverReturnsOriginalOrder() {
        // Run multiple times to increase confidence
        repeat(50) {
            val tiles = engine.shuffleLetters("CAT", level = 2)
            val result = tiles.map { it.letter }.joinToString("")
            assertNotEquals("CAT", result, "Shuffle returned original order on iteration $it")
        }
    }

    @Test
    fun shuffleTileIdsAreSequential() {
        val tiles = engine.shuffleLetters("HELLO", level = 3)
        assertEquals(listOf(0, 1, 2, 3, 4), tiles.map { it.id })
    }

    @Test
    fun shuffleTilesStartUnplaced() {
        val tiles = engine.shuffleLetters("CAT", level = 1)
        assertTrue(tiles.all { !it.isPlaced })
    }

    @Test
    fun softShuffleLevel1IsCloseToOriginal() {
        // Level 1 soft shuffle should only move 1-2 letters
        var closeCount = 0
        repeat(30) {
            val tiles = engine.shuffleLetters("CAT", level = 1)
            val result = tiles.map { it.letter }
            val original = "CAT".toList()
            val matchingPositions = result.zip(original).count { (a, b) -> a == b }
            // At least 1 letter should be in original position for 3-letter word soft shuffle
            if (matchingPositions >= 1) closeCount++
        }
        assertTrue(closeCount > 15, "Soft shuffle should usually keep some letters in place")
    }

    // === checkAnswer tests ===

    @Test
    fun checkAnswerCorrectWord() {
        val slots = listOf<Char?>('C', 'A', 'T')
        assertTrue(engine.checkAnswer(slots, "CAT"))
    }

    @Test
    fun checkAnswerWrongWord() {
        val slots = listOf<Char?>('T', 'A', 'C')
        assertFalse(engine.checkAnswer(slots, "CAT"))
    }

    @Test
    fun checkAnswerPartiallyFilled() {
        val slots = listOf<Char?>('C', null, 'T')
        assertFalse(engine.checkAnswer(slots, "CAT"))
    }

    @Test
    fun checkAnswerAllEmpty() {
        val slots = listOf<Char?>(null, null, null)
        assertFalse(engine.checkAnswer(slots, "CAT"))
    }

    @Test
    fun checkAnswerWrongLength() {
        val slots = listOf<Char?>('C', 'A')
        assertFalse(engine.checkAnswer(slots, "CAT"))
    }

    @Test
    fun checkAnswerCaseInsensitive() {
        val slots = listOf<Char?>('c', 'a', 't')
        assertTrue(engine.checkAnswer(slots, "CAT"))
    }

    // === isComplete tests ===

    @Test
    fun isCompleteAllFilled() {
        assertTrue(engine.isComplete(listOf('C', 'A', 'T')))
    }

    @Test
    fun isCompleteWithNulls() {
        assertFalse(engine.isComplete(listOf('C', null, 'T')))
    }

    @Test
    fun isCompleteAllEmpty() {
        assertFalse(engine.isComplete(listOf(null, null, null)))
    }
}

