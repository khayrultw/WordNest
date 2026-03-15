# 🔊 Sprint 3 — Audio & Feedback
**Goal:** Word audio plays automatically. Letter phonics play on tap. Correct and wrong animations work. Prototype is testable with real kids.

**Duration:** Week 3

---

### TASK-014 · Implement AudioPlayer (expect/actual)
**Size:** L | **Type:** Feature

- Create `AudioPlayer.kt` in `commonMain` as an `expect class`
- Android `actual` implementation using `MediaPlayer` — `play(filePath)`, `stop()`, `release()`
- iOS `actual` implementation using `AVAudioPlayer` — same interface
- Handle audio resource paths correctly on both platforms (resources bundled differently)
- Test: play a short MP3 on Android emulator and iOS simulator

---

### TASK-015 · Auto-play word audio on load
**Size:** S | **Type:** Feature

- In `GameViewModel.loadNextWord()`, call `audioPlayer.play(word.audioPath)` after state is set
- Add a short 300ms delay before play so the screen has settled before sound starts
- Wire the speaker icon button to replay `audioPlayer.play(word.audioPath)`
- Add placeholder MP3 files for the 5 sample animals words for testing

---

### TASK-016 · Letter phonics sound on tile tap
**Size:** S | **Type:** Feature

- Add a phonics audio file per letter A–Z (26 files: `phonic_a.mp3` … `phonic_z.mp3`)
- When a tile is tapped (before it moves to a slot), play the corresponding phonics file
- Use a short audio clip, under 0.5 seconds
- Ensure the phonics sound does not interrupt the word audio if it is still playing

---

### TASK-017 · Correct answer animation
**Size:** M | **Type:** UI

- When `isCorrect` becomes true:
  - All letter slots flash green simultaneously
  - PictureCard scales up with a spring bounce animation
  - Confetti particles rain down from the top of the screen (use a simple Compose canvas animation — no library needed)
- Play `correct_chime.mp3` at the same moment
- Animation completes within 1 second, then the 1.5 second wait begins

---

### TASK-018 · Wrong answer animation
**Size:** S | **Type:** UI

- When a wrong letter is placed in the final slot (word is complete but incorrect):
  - All slots shake horizontally (translate animation, 3 quick oscillations)
  - Slots flash red briefly then return to normal colour
  - Wrong tile is ejected back to the pool automatically
  - Play `wrong_tap.mp3` (soft, not harsh — a gentle dull thud)
- No text shown, no score penalty

---

### TASK-019 · Add 20 Level 1 words with full assets
**Size:** L | **Type:** Content

- Source or create 20 animal word images (PNG, 400×400px, cartoon style, white background)
- Record or source 20 audio files — native speaker, clear, slow pronunciation
- Populate `animals.json` with all 20 entries
- Test each image loads correctly and each audio file plays correctly
- Commit all assets to the repository under `composeApp/src/commonMain/composeResources/`

---

### TASK-020 · Internal playtest — Level 1
**Size:** M | **Type:** QA

- Install the build on at least one real Android device
- Play through all 20 words manually
- Check: audio timing, animation smoothness, tap responsiveness, tile sizes feel right for small fingers
- Log any issues as new tasks before Sprint 4 begins

---

## ✅ Sprint 3 Done When:
- [ ] Word audio plays automatically on every new word
- [ ] Speaker button replays audio
- [ ] Letter tap plays phonics sound
- [ ] Correct animation (bounce + confetti + chime) plays
- [ ] Wrong animation (shake + red flash + thud) plays
- [ ] 20 Level 1 animal words playable end to end
- [ ] Real device playtest completed and issues logged

