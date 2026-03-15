package com.kht.testapp.util

/**
 * Audio player interface for playing word audio and sound effects.
 * Platform-specific implementations provided via Koin DI.
 *
 * TODO: Sprint 3 — Implement Android (MediaPlayer) and iOS (AVAudioPlayer) implementations
 */
interface AudioPlayer {
    fun play(filePath: String)
    fun stop()
    fun release()
}
