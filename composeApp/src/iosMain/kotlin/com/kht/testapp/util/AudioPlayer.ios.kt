package com.kht.testapp.util

import platform.AVFAudio.AVSpeechBoundaryImmediate
import platform.AVFAudio.AVSpeechSynthesisVoice
import platform.AVFAudio.AVSpeechSynthesizer
import platform.AVFAudio.AVSpeechUtterance
import platform.AudioToolbox.AudioServicesPlaySystemSound

/**
 * iOS implementation of AudioPlayer.
 * Uses AVSpeechSynthesizer for word/letter pronunciation and system sounds for effects.
 */
class IosAudioPlayer : AudioPlayer {

    private val synthesizer = AVSpeechSynthesizer()

    /** Phonics map: letter → phonics sound text for TTS */
    private val phonicsMap = mapOf(
        'A' to "aah", 'B' to "buh", 'C' to "kuh", 'D' to "duh",
        'E' to "eh", 'F' to "fuh", 'G' to "guh", 'H' to "huh",
        'I' to "ih", 'J' to "juh", 'K' to "kuh", 'L' to "luh",
        'M' to "muh", 'N' to "nuh", 'O' to "oh", 'P' to "puh",
        'Q' to "kwuh", 'R' to "ruh", 'S' to "sss", 'T' to "tuh",
        'U' to "uh", 'V' to "vuh", 'W' to "wuh", 'X' to "ks",
        'Y' to "yuh", 'Z' to "zzz",
    )

    override fun speakWord(text: String) {
        synthesizer.stopSpeakingAtBoundary(AVSpeechBoundaryImmediate)
        val utterance = AVSpeechUtterance(string = text.lowercase())
        utterance.voice = AVSpeechSynthesisVoice.voiceWithLanguage("en-US")
        utterance.rate = 0.4f  // Slow for children
        utterance.pitchMultiplier = 1.1f // Slightly higher, friendlier
        synthesizer.speakUtterance(utterance)
    }

    override fun speakLetter(letter: Char) {
        synthesizer.stopSpeakingAtBoundary(AVSpeechBoundaryImmediate)
        val phonics = phonicsMap[letter.uppercaseChar()] ?: letter.toString()
        val utterance = AVSpeechUtterance(string = phonics)
        utterance.voice = AVSpeechSynthesisVoice.voiceWithLanguage("en-US")
        utterance.rate = 0.35f
        utterance.pitchMultiplier = 1.1f
        synthesizer.speakUtterance(utterance)
    }

    override fun playCorrectSound() {
        // System sound 1025 = a pleasant short chime
        AudioServicesPlaySystemSound(1025u)
    }

    override fun playWrongSound() {
        // System sound 1053 = a gentle low tone
        AudioServicesPlaySystemSound(1053u)
    }

    override fun stop() {
        synthesizer.stopSpeakingAtBoundary(AVSpeechBoundaryImmediate)
    }

    override fun release() {
        synthesizer.stopSpeakingAtBoundary(AVSpeechBoundaryImmediate)
    }
}
