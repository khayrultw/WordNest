package com.kht.testapp.util

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.speech.tts.TextToSpeech
import java.util.Locale

/**
 * Android implementation of AudioPlayer.
 * Uses TextToSpeech for word/letter pronunciation and ToneGenerator for sound effects.
 */
class AndroidAudioPlayer(context: Context) : AudioPlayer {

    private var tts: TextToSpeech? = null
    private var isTtsReady = false
    private val toneGenerator = ToneGenerator(AudioManager.STREAM_MUSIC, 80)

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

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.let { engine ->
                    engine.language = Locale.US
                    engine.setSpeechRate(0.8f) // Slightly slower for children
                    engine.setPitch(1.1f)      // Slightly higher pitch, friendlier
                    isTtsReady = true
                }
            }
        }
    }

    override fun speakWord(text: String) {
        if (isTtsReady) {
            tts?.speak(text.lowercase(), TextToSpeech.QUEUE_FLUSH, null, "word_${text}")
        }
    }

    override fun speakLetter(letter: Char) {
        if (isTtsReady) {
            val phonics = phonicsMap[letter.uppercaseChar()] ?: letter.toString()
            tts?.speak(phonics, TextToSpeech.QUEUE_FLUSH, null, "letter_${letter}")
        }
    }

    override fun playCorrectSound() {
        // Play a pleasant ascending tone for correct answers
        toneGenerator.startTone(ToneGenerator.TONE_PROP_ACK, 200)
    }

    override fun playWrongSound() {
        // Play a soft low tone for wrong answers
        toneGenerator.startTone(ToneGenerator.TONE_PROP_NACK, 150)
    }

    override fun stop() {
        tts?.stop()
    }

    override fun release() {
        tts?.shutdown()
        tts = null
        isTtsReady = false
        try {
            toneGenerator.release()
        } catch (_: Exception) {
            // ToneGenerator may already be released
        }
    }
}
