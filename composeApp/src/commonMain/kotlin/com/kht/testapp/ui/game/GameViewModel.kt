package com.kht.testapp.ui.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kht.testapp.data.Word
import com.kht.testapp.data.WordRepository
import com.kht.testapp.domain.GameEngine
import com.kht.testapp.domain.LetterTile
import com.kht.testapp.util.AudioPlayer
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * UI state for the game screen.
 */
data class GameUiState(
    val currentWord: Word? = null,
    val letterTiles: List<LetterTile> = emptyList(),
    val slots: List<Char?> = emptyList(),
    val isCorrect: Boolean = false,
    val isWrongComplete: Boolean = false,
    val showCelebration: Boolean = false,
    val wordsCompletedThisSession: Int = 0,
    val sessionSize: Int = 10,
    val isSessionComplete: Boolean = false,
    val isLoading: Boolean = true,
)

/**
 * ViewModel for the core game loop.
 *
 * Manages word loading, letter tile shuffling, slot placement,
 * answer checking, audio playback (TTS + sound effects),
 * and auto-advance after correct answers.
 */
class GameViewModel(
    private val wordRepository: WordRepository,
    private val gameEngine: GameEngine,
    private val audioPlayer: AudioPlayer,
) : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    /** All words for the current category, loaded once per session */
    private var wordPool: List<Word> = emptyList()

    /** Index into the word pool for the current session */
    private var currentWordIndex: Int = 0

    /**
     * Starts a game session for the given category.
     * Loads words and shows the first one.
     */
    fun startSession(category: String = "animals") {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                wordPool = wordRepository.getWordsByCategory(category).shuffled()
                currentWordIndex = 0
                _uiState.update { it.copy(wordsCompletedThisSession = 0, isSessionComplete = false) }
                loadNextWord()
            } catch (e: Exception) {
                // If category has no words, stay on loading
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    /**
     * Loads the next word from the pool, shuffles its letters, and resets slots.
     * Auto-plays the word audio after a short delay for screen settle.
     */
    fun loadNextWord() {
        if (wordPool.isEmpty()) return

        val state = _uiState.value
        if (state.wordsCompletedThisSession >= state.sessionSize) {
            _uiState.update { it.copy(isSessionComplete = true, isLoading = false) }
            return
        }

        // Wrap around if we've shown all words
        if (currentWordIndex >= wordPool.size) {
            currentWordIndex = 0
        }

        val word = wordPool[currentWordIndex]
        currentWordIndex++

        val tiles = gameEngine.shuffleLetters(word.text, word.level)
        val emptySlots = List(word.text.length) { null as Char? }

        _uiState.update {
            it.copy(
                currentWord = word,
                letterTiles = tiles,
                slots = emptySlots,
                isCorrect = false,
                isWrongComplete = false,
                showCelebration = false,
                isLoading = false,
            )
        }

        // Auto-play word audio after a 300ms delay so the screen has settled
        viewModelScope.launch {
            delay(300L)
            audioPlayer.speakWord(word.text)
        }
    }

    /**
     * Replays the current word audio when the speaker button is tapped.
     */
    fun replayWordAudio() {
        val word = _uiState.value.currentWord ?: return
        audioPlayer.speakWord(word.text)
    }

    /**
     * Places a letter tile into the next available empty slot.
     * Plays the phonics sound of the letter before placement.
     * Automatically checks the answer if all slots become filled.
     */
    fun placeLetter(tile: LetterTile) {
        val state = _uiState.value
        if (state.isCorrect) return // Don't accept input during celebration

        val word = state.currentWord ?: return

        // Find next empty slot
        val emptyIndex = state.slots.indexOfFirst { it == null }
        if (emptyIndex == -1) return // All slots full

        // Play phonics sound for this letter
        audioPlayer.speakLetter(tile.letter)

        // Mark tile as placed
        val updatedTiles = state.letterTiles.map {
            if (it.id == tile.id) it.copy(isPlaced = true) else it
        }

        // Fill the slot
        val updatedSlots = state.slots.toMutableList()
        updatedSlots[emptyIndex] = tile.letter

        _uiState.update {
            it.copy(
                letterTiles = updatedTiles,
                slots = updatedSlots,
                isWrongComplete = false,
            )
        }

        // Check answer if all slots are filled
        if (gameEngine.isComplete(updatedSlots)) {
            if (gameEngine.checkAnswer(updatedSlots, word.text)) {
                onCorrectAnswer()
            } else {
                onWrongAnswer()
            }
        }
    }

    /**
     * Removes a letter from a filled slot and returns it to the tile pool.
     */
    fun removeLetter(slotIndex: Int) {
        val state = _uiState.value
        if (state.isCorrect) return

        val letter = state.slots.getOrNull(slotIndex) ?: return

        // Clear the slot
        val updatedSlots = state.slots.toMutableList()
        updatedSlots[slotIndex] = null

        // Find the first placed tile with this letter and un-place it
        val updatedTiles = state.letterTiles.toMutableList()
        val tileIndex = updatedTiles.indexOfFirst { it.isPlaced && it.letter == letter }
        if (tileIndex != -1) {
            updatedTiles[tileIndex] = updatedTiles[tileIndex].copy(isPlaced = false)
        }

        _uiState.update {
            it.copy(
                letterTiles = updatedTiles,
                slots = updatedSlots,
                isWrongComplete = false,
            )
        }
    }

    /**
     * Handles a correct answer:
     * - Plays correct chime
     * - Shows celebration overlay (confetti)
     * - Auto-advances to next word after 2s
     */
    private fun onCorrectAnswer() {
        audioPlayer.playCorrectSound()

        _uiState.update {
            it.copy(
                isCorrect = true,
                showCelebration = true,
                wordsCompletedThisSession = it.wordsCompletedThisSession + 1,
            )
        }

        viewModelScope.launch {
            // Speak the word during celebration
            delay(300L)
            _uiState.value.currentWord?.let { audioPlayer.speakWord(it.text) }

            // Wait for celebration to finish, then advance
            delay(1700L)
            loadNextWord()
        }
    }

    /**
     * Handles a wrong complete answer:
     * - Plays wrong tap sound
     * - Triggers shake + red flash animation
     * - Ejects the last placed tile after animation
     */
    private fun onWrongAnswer() {
        audioPlayer.playWrongSound()

        _uiState.update { it.copy(isWrongComplete = true) }

        viewModelScope.launch {
            delay(600L) // Give time for shake animation
            ejectLastTile()
        }
    }

    /**
     * Removes the last placed tile from its slot and returns it to the pool.
     */
    private fun ejectLastTile() {
        val state = _uiState.value
        // Find the last filled slot
        val lastFilledIndex = state.slots.indexOfLast { it != null }
        if (lastFilledIndex != -1) {
            removeLetter(lastFilledIndex)
        }
        _uiState.update { it.copy(isWrongComplete = false) }
    }

    override fun onCleared() {
        super.onCleared()
        audioPlayer.release()
    }
}
