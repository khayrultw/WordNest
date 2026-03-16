package com.kht.testapp.util

/**
 * Audio player interface combining TTS (text-to-speech) for word/letter pronunciation
 * and sound effects for game feedback.
 *
 * Platform-specific implementations:
 * - Android: TextToSpeech + ToneGenerator
 * - iOS: AVSpeechSynthesizer + SystemSounds
 * - JVM: Stub
 */
interface AudioPlayer {

    /**
     * Speaks a word aloud using platform TTS.
     * Used when a new word loads and when the speaker icon is tapped.
     */
    fun speakWord(text: String)

    /**
     * Speaks the phonics sound of a single letter using TTS.
     * Called when a letter tile is tapped before placement.
     */
    fun speakLetter(letter: Char)

    /**
     * Plays a short celebratory chime for correct answers.
     */
    fun playCorrectSound()

    /**
     * Plays a soft thud/buzz for wrong answers.
     */
    fun playWrongSound()

    /**
     * Stops any currently playing audio.
     */
    fun stop()

    /**
     * Releases all audio resources. Call when the player is no longer needed.
     */
    fun release()
}
