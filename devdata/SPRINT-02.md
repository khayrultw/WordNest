# 🎮 Sprint 2 — Core Game Loop
**Goal:** The child can see a picture, see shuffled letter tiles, and drag them into slots to form the word. Answer checking works.

**Duration:** Week 2

---

### TASK-007 · Build PictureCard composable
**Size:** S | **Type:** UI

- Create `PictureCard.kt` composable that takes an `imagePath` and renders it in a large rounded card
- Use Compose Resources (`painterResource`) to load the image from bundled drawable resources
- Show a placeholder colour while the image loads
- Animates with a subtle bounce using `animateScaleAsState` when `isCorrect` flips to true

---

### TASK-008 · Build LetterSlots composable
**Size:** M | **Type:** UI

- Create `LetterSlots.kt` composable that renders N empty boxes side by side
- Each box is a rounded square with a border, sized to fit one letter
- Filled slots show the letter centred in the box in bold
- Tapping a filled slot removes the letter and returns it to the tile pool
- Correct state: all boxes flash green briefly

---

### TASK-009 · Build LetterTiles composable
**Size:** M | **Type:** UI

- Create `LetterTiles.kt` composable that renders the shuffled letter tiles
- Each tile is a rounded square, slightly raised (shadow), with a large bold letter
- Tiles flow in a horizontal row; for 6–7 letter words wrap into 2 rows
- Placed tiles disappear from the pool (marked as used)
- Tapping a tile places it in the next available empty slot

---

### TASK-010 · Implement GameEngine — shuffle logic
**Size:** S | **Type:** Logic

- Create `GameEngine.kt`
- `shuffleLetters(word: String): List<LetterTile>` — returns fully shuffled tiles
- Level 1 special case: shuffle is "soft" (only 1 or 2 letters swapped from correct order)
- Levels 2–5: fully randomised
- Ensure shuffle never returns the word in the correct order (re-shuffle if it does)

---

### TASK-011 · Implement GameEngine — answer checking
**Size:** S | **Type:** Logic

- `checkAnswer(slots: List<Char?>, word: String): Boolean`
- Returns true only when all slots are filled and match the word exactly
- Called automatically whenever a tile is placed (real-time check, not a submit button)
- Write unit tests: correct word, wrong word, partially filled slots

---

### TASK-012 · Build GameViewModel
**Size:** M | **Type:** Feature

- Create `GameViewModel.kt` using Koin's `koinViewModel` with Compose ViewModel support
- State: `currentWord`, `letterTiles`, `slots`, `isCorrect`
- `loadNextWord()` — picks from repository, shuffles tiles, resets slots
- `placeLetter(tile)` — fills next empty slot, checks answer
- `removeLetter(slotIndex)` — returns tile to pool
- Auto-calls `loadNextWord()` after a 1.5 second delay when `isCorrect` is true

---

### TASK-013 · Assemble GameScreen layout
**Size:** M | **Type:** UI

- Compose `PictureCard`, `LetterSlots`, `LetterTiles` into `GameScreen.kt`
- Wire to `GameViewModel`
- Layout: picture top half, slots middle, tiles bottom
- Progress dots row at the bottom (filled dot per word completed this session, max 10)
- Speaker icon button top-right (plays audio — stubbed for now, wired in Sprint 3)
- Confirm the full loop: picture shows → tiles appear → placing all letters → word completes

---

## ✅ Sprint 2 Done When:
- [ ] Can see a picture and shuffled tiles on screen
- [ ] Tapping tiles fills the slots in order
- [ ] Tapping a filled slot returns the letter
- [ ] `isCorrect` becomes true when word is complete
- [ ] Screen auto-loads next word after 1.5 seconds
- [ ] Progress dots update correctly

