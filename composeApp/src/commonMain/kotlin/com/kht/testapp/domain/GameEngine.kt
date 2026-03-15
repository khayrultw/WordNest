package com.kht.testapp.domain

import kotlin.random.Random

/**
 * A single letter tile used in the game.
 *
 * @param id Unique identifier for this tile instance (allows duplicate letters)
 * @param letter The character on this tile
 * @param isPlaced Whether this tile is currently placed in a slot
 */
data class LetterTile(
    val id: Int,
    val letter: Char,
    val isPlaced: Boolean = false,
)

/**
 * Core game logic: shuffle letters and check answers.
 */
class GameEngine {

    /**
     * Creates shuffled letter tiles for a word.
     *
     * Level 1: "soft" shuffle — only 1–2 letters swapped from correct order.
     * Levels 2–5: fully randomised.
     * Guarantee: the result is never in the correct order.
     */
    fun shuffleLetters(word: String, level: Int = 1): List<LetterTile> {
        val letters = word.uppercase().toList()

        if (letters.size <= 1) {
            return letters.mapIndexed { i, c -> LetterTile(id = i, letter = c) }
        }

        val shuffled = if (level == 1) {
            softShuffle(letters)
        } else {
            fullShuffle(letters)
        }

        return shuffled.mapIndexed { i, c -> LetterTile(id = i, letter = c) }
    }

    /**
     * Soft shuffle for Level 1: swap only 1–2 adjacent pairs.
     * Result is close to original but never identical.
     */
    private fun softShuffle(letters: List<Char>): List<Char> {
        val result = letters.toMutableList()
        val swapCount = if (letters.size <= 3) 1 else Random.nextInt(1, 3)

        repeat(swapCount) {
            val index = Random.nextInt(0, result.size - 1)
            val temp = result[index]
            result[index] = result[index + 1]
            result[index + 1] = temp
        }

        // Guarantee it's not in original order
        if (result == letters) {
            val temp = result[0]
            result[0] = result[result.size - 1]
            result[result.size - 1] = temp
        }

        return result
    }

    /**
     * Full shuffle for Levels 2–5.
     * Re-shuffles if the result accidentally matches the correct order.
     */
    private fun fullShuffle(letters: List<Char>): List<Char> {
        var shuffled: List<Char>
        var attempts = 0
        do {
            shuffled = letters.shuffled()
            attempts++
        } while (shuffled == letters && attempts < 20)

        // Failsafe: if still in order after 20 attempts, force swap first and last
        if (shuffled == letters) {
            val mutable = shuffled.toMutableList()
            val temp = mutable[0]
            mutable[0] = mutable[mutable.size - 1]
            mutable[mutable.size - 1] = temp
            shuffled = mutable
        }

        return shuffled
    }

    /**
     * Checks if the placed letters match the target word.
     *
     * @param slots The current slot contents (null = empty slot)
     * @param word The target word in UPPERCASE
     * @return true only when all slots are filled AND match the word exactly
     */
    fun checkAnswer(slots: List<Char?>, word: String): Boolean {
        if (slots.size != word.length) return false
        if (slots.any { it == null }) return false
        val joined = slots.filterNotNull().joinToString("")
        return joined.equals(word, ignoreCase = true)
    }

    /**
     * Checks if all slots are filled (regardless of correctness).
     */
    fun isComplete(slots: List<Char?>): Boolean {
        return slots.none { it == null }
    }
}
