package com.kht.testapp.data

import kotlinx.serialization.Serializable

/**
 * Represents a single word entry in the game.
 *
 * @param id Unique identifier for this word
 * @param text The word in UPPERCASE (e.g. "CAT")
 * @param imagePath Filename of the picture (e.g. "cat.png")
 * @param audioPath Filename of the audio (e.g. "cat.mp3")
 * @param category Grouping label (e.g. "animals")
 * @param level Difficulty 1–5 based on word length
 */
@Serializable
data class Word(
    val id: Int,
    val text: String,
    val imagePath: String,
    val audioPath: String,
    val category: String,
    val level: Int,
)

