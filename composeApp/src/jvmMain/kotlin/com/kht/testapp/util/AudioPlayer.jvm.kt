package com.kht.testapp.util

/**
 * JVM Desktop stub implementation of AudioPlayer.
 * Logs audio events to console for development/testing.
 */
class JvmAudioPlayer : AudioPlayer {

    override fun speakWord(text: String) {
        println("[AudioPlayer] Speaking word: $text")
    }

    override fun speakLetter(letter: Char) {
        println("[AudioPlayer] Speaking letter phonics: $letter")
    }

    override fun playCorrectSound() {
        println("[AudioPlayer] Playing correct chime")
        try {
            java.awt.Toolkit.getDefaultToolkit().beep()
        } catch (_: Exception) {
            // Headless environment
        }
    }

    override fun playWrongSound() {
        println("[AudioPlayer] Playing wrong tap sound")
    }

    override fun stop() {
        // No-op on JVM
    }

    override fun release() {
        // No-op on JVM
    }
}
