# 🗂️ WordNest — Sprint Plan
### Compose Multiplatform (Kotlin) · Android + iOS

---

## Sprint Overview

| Sprint | Name | Duration | Goal |
|--------|------|----------|------|
| Sprint 1 | Project Setup | Week 1 | Repo, architecture, empty screens running on device |
| Sprint 2 | Core Game Loop | Week 2 | Picture + shuffled tiles + answer check working |
| Sprint 3 | Audio & Feedback | Week 3 | Sound plays, correct/wrong feedback, prototype done |
| Sprint 4 | Points Engine | Week 4 | Points awarded, counter on screen, animated bubble |
| Sprint 5 | First Reward | Week 5 | 100pt reward milestone + Level 1 full content |
| Sprint 6 | Repetition System | Week 6 | Mastery tracking, session queue, word review logic |
| Sprint 7 | Level 2 + 3 Words | Week 7 | 4 and 5 letter words, level progression, more rewards |
| Sprint 8 | Level 4 + 5 Words | Week 8 | 6 and 7 letter words, streak bonus, all rewards |
| Sprint 9 | Reward Polish + Category Master | Week 9 | Trophy shelf polish, reward animations, Category Master badges |
| Sprint 10 | Parent Tools | Week 10 | PIN-locked settings, progress screen, child name |
| Sprint 11 | QA — Android | Week 11 | Full test pass on Android devices |
| Sprint 12 | QA — iOS + Release | Week 12 | Full test pass on iOS, store submission |

Each sprint is one week. Each task is sized to be completable in 1–3 hours. Story points use T-shirt sizing: **S** = ~1h, **M** = ~2–3h, **L** = ~4–6h.

---

---

## 🏁 Sprint 1 — Project Setup
**Goal:** The project builds and runs on a real Android device and iOS simulator with empty placeholder screens.

---

### TASK-001 · Create CMP project from template
**Size:** M | **Type:** Setup

- Use the Kotlin Multiplatform wizard (JetBrains Fleet or IntelliJ) to generate a fresh CMP project
- Targets: `androidApp`, `iosApp`, `commonMain`
- Confirm empty Compose screen renders on Android emulator and iOS simulator
- Commit to version control with a `.gitignore` for Kotlin/Gradle/Xcode

---

### TASK-002 · Configure libs.versions.toml
**Size:** S | **Type:** Setup

- Add all dependencies from the README tech stack to `libs.versions.toml`
- Libraries: Navigation Compose, Koin, Multiplatform Settings, Kotlinx Serialization, Kotlinx Coroutines
- Sync and confirm no dependency conflicts
- Run a clean build — zero errors, zero warnings

---

### TASK-003 · Set up folder structure
**Size:** S | **Type:** Setup

- Create all package folders as defined in the README project structure
- Add empty placeholder `.kt` files with `// TODO` in each package so the structure is visible
- Create `composeApp/src/commonMain/composeResources/` with subdirectories: `files/words/`, `files/audio/`, `drawable/`

---

### TASK-004 · Set up navigation with Navigation Compose
**Size:** M | **Type:** Feature

- Create `HomeScreen`, `GameScreen`, `RewardScreen`, `SettingsScreen`, `ProgressScreen` as empty Composable screens
- Wire up Navigation Compose so tapping a button on HomeScreen navigates to GameScreen and back
- Confirm back press works correctly on both platforms

---

### TASK-005 · Set up app theme
**Size:** M | **Type:** UI

- Define `Colors.kt` with a child-friendly bright palette (primary, secondary, background, surface, correct green, wrong red, points gold)
- Define `Typography.kt` with rounded, large, readable font (use a Google Font or bundled font)
- Apply theme in `App.kt` so all screens inherit it
- Add app icon placeholder (can be a coloured square for now)

---

### TASK-006 · Create Word data model + JSON loader
**Size:** M | **Type:** Feature

- Create `Word.kt` data class with all fields: id, text, imagePath, audioPath, category, level
- Create a sample `animals.json` with 5 placeholder entries
- Implement `WordRepository.kt` that reads the JSON from resources and returns a `List<Word>`
- Write a simple unit test that loads the JSON and asserts the list has 5 items

---

**Sprint 1 Done When:**
- [ ] App builds and runs on Android and iOS
- [ ] Navigation between HomeScreen and GameScreen works
- [ ] `WordRepository` loads from JSON successfully
- [ ] Theme applied, no hardcoded colours anywhere

---

---

## 🎮 Sprint 2 — Core Game Loop
**Goal:** The child can see a picture, see shuffled letter tiles, and drag them into slots to form the word. Answer checking works.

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

**Sprint 2 Done When:**
- [ ] Can see a picture and shuffled tiles on screen
- [ ] Tapping tiles fills the slots in order
- [ ] Tapping a filled slot returns the letter
- [ ] `isCorrect` becomes true when word is complete
- [ ] Screen auto-loads next word after 1.5 seconds
- [ ] Progress dots update correctly

---

---

## 🔊 Sprint 3 — Audio & Feedback
**Goal:** Word audio plays automatically. Letter phonics play on tap. Correct and wrong animations work. Prototype is testable with real kids.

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

**Sprint 3 Done When:**
- [ ] Word audio plays automatically on every new word
- [ ] Speaker button replays audio
- [ ] Letter tap plays phonics sound
- [ ] Correct animation (bounce + confetti + chime) plays
- [ ] Wrong animation (shake + red flash + thud) plays
- [ ] 20 Level 1 animal words playable end to end
- [ ] Real device playtest completed and issues logged

---

---

## 🪙 Sprint 4 — Points Engine
**Goal:** Points are awarded on correct answers, displayed on screen with animation, and persisted between sessions.

---

### TASK-021 · Implement PointsEngine
**Size:** M | **Type:** Logic

- Create `PointsEngine.kt`
- `calculatePoints(level: Int, isFirstTime: Boolean, isPerfectAttempt: Boolean): Int`
  - Base: Level 1=10, Level 2=15, Level 3=20, Level 4=25, Level 5=30
  - First-time correct bonus: +5
  - Perfect attempt (no wrong tiles placed): +5
  - Returns total points for this answer
- Write unit tests covering all combinations

---

### TASK-022 · Implement PointsStore
**Size:** M | **Type:** Feature

- Create `PointsStore.kt` using `multiplatform-settings`
- `getTotalPoints(): Int`
- `addPoints(amount: Int)`
- `resetPoints()` — for parent use only
- Points persist between app sessions and survive app restarts
- Thread-safe: all writes happen on a coroutine background thread

---

### TASK-023 · Build PointsCounter composable
**Size:** M | **Type:** UI

- Create `PointsCounter.kt` composable
- Shows current total points with a gold coin icon on the left
- When points are added, a `+10` or `+20` floating bubble animates upward from the counter and fades out
- Counter itself pulses briefly (scale 1.0 → 1.2 → 1.0) when points are added
- Display in top-left corner of `GameScreen`

---

### TASK-024 · Build TrophyProgress composable
**Size:** M | **Type:** UI

- Create a small trophy icon that sits next to the points counter
- Shows a mini fill indicator — how close the child is to the next reward milestone
- Example: at 60 points heading to 100, the trophy is 60% filled
- Updates smoothly with an animated fill transition when points are added
- Tapping the trophy shows a subtle pulse animation (no navigation — trophy shelf is on HomeScreen)

---

### TASK-025 · Wire points into GameViewModel
**Size:** S | **Type:** Feature

- In `GameViewModel`, after a correct answer:
  - Determine `isFirstTime` by checking the word's mastery count
  - Determine `isPerfectAttempt` by tracking whether any wrong tiles were placed this round
  - Call `PointsEngine.calculatePoints()` and `PointsStore.addPoints()`
  - Expose `lastPointsAwarded: Int` as state so the UI can animate the bubble
- Reset `isPerfectAttempt` tracking when a new word loads

---

### TASK-026 · Show points on HomeScreen
**Size:** S | **Type:** UI

- Display total points at the top of `HomeScreen` with a coin icon
- Reads from `PointsStore` using a simple `collectAsState` or direct read on composition
- Value is always up-to-date when the child returns to Home after a session

---

**Sprint 4 Done When:**
- [ ] Correct answer awards points based on level
- [ ] First-time and perfect attempt bonuses awarded correctly
- [ ] Floating bubble animation plays on every points award
- [ ] Candy jar fill indicator updates toward next milestone
- [ ] Points persist across app restarts
- [ ] Points total visible on both HomeScreen and GameScreen

---

---

## 🍭 Sprint 5 — First Reward + Full Level 1 Content
**Goal:** The 100-point reward milestone fires correctly. All Level 1 words across all 6 categories are in the app.

---

### TASK-027 · Implement RewardManager
**Size:** M | **Type:** Logic

- Create `RewardManager.kt`
- Define 4 configurable reward milestones, each with a point threshold and an `isActive` flag
- Default thresholds: 100, 200, 500, 1000 — all overridable by parent in Settings
- `checkMilestone(previousPoints: Int, newPoints: Int): RewardMilestone?` — returns the milestone if a threshold was crossed, null if not
- If multiple thresholds are crossed in one award, return only the highest one
- `markCollected(milestoneId)` — records that the child has acknowledged the reward
- Write unit tests: threshold crossing, multi-threshold edge case, already-collected milestone not re-triggering

---

### TASK-028 · Build RewardScreen
**Size:** M | **Type:** UI

- Create `RewardScreen.kt` — full-screen composable triggered by `RewardManager`
- Large trophy illustration fills the centre of the screen
- Confetti animation rains down from the top
- Big friendly text animates in: **"You did it!"**
- Second line: **"Go find Mum / Dad!"** (or parent's custom prompt if configured)
- If child name is set in Settings: **"Amazing, [Name]!"** appears above
- Play `reward_chime.mp3` + `reward_prompt.mp3` voice line simultaneously
- A large green **"✓ I got my reward!"** button at the bottom — child must tap this to continue
- Screen does not auto-dismiss — it waits for the child to tap the button
- On tap: milestone marked as collected, game resumes

---

### TASK-029 · Wire RewardScreen into game flow
**Size:** M | **Type:** Feature

- After `PointsStore.addPoints()`, call `RewardManager.checkMilestone()`
- If a milestone is returned and not already collected, pause the game and push `RewardScreen`
- When `RewardScreen` dismisses (after button tap), pop back to `GameScreen`
- The reward fires even if the milestone is crossed mid-session
- Optional: trigger a push notification to the parent's device when a milestone is reached (Android and iOS notification permission flow)

---

### TASK-030 · Build Trophy Shelf on HomeScreen
**Size:** S | **Type:** UI

- A small row of trophy icons at the top of `HomeScreen` below the points counter
- One trophy slot per configured milestone (up to 4)
- Collected milestones: full-colour gold trophy icon
- Uncollected milestones: greyed-out silhouette with a small fill bar showing progress
- Tapping a collected trophy shows the date it was earned (small tooltip)
- No text labels — icons and visual state only

---

### TASK-031 · Add Level 1 content — Food, Colors, Body, Home, Nature
**Size:** L | **Type:** Content

- Source or create images and audio for all Level 1 words across 5 remaining categories
- Food: EGG, JAM, NUT, PEA, YAM, FIG, COD (~7 words)
- Colors: RED, TAN (~2 words)
- Body: ARM, EAR, EYE, JAW, LEG, LIP, RIB, TOE (~8 words)
- Home: BED, BOX, CUP, JUG, MAT, MOP, POT, TUB (~8 words)
- Nature: SUN, SKY, ICE, MUD, SEA (~5 words)
- Populate each category JSON file
- Test all assets load and audio plays correctly

---

### TASK-032 · Build HomeScreen category cards
**Size:** M | **Type:** UI

- Build `HomeScreen` with 6 category cards in a 2-column grid
- Each card: category illustration, category name label, progress indicator (X words mastered / total)
- Tapping a card starts a session for that category
- Points counter and trophy shelf at the top of the screen
- Settings icon (lock icon) in the top-right corner — navigates to Settings (stubbed for now)

---

**Sprint 5 Done When:**
- [ ] 100-point reward screen fires, shows trophy + "Go find Mum/Dad!", and waits for child to tap confirmation
- [ ] Milestone is marked as collected and does not re-trigger
- [ ] Trophy shelf on HomeScreen shows collected and uncollected milestones
- [ ] All Level 1 words across all 6 categories are playable
- [ ] HomeScreen shows all 6 category cards with real content
- [ ] Full Level 1 playtest completed on a real device

---

---

## 🔁 Sprint 6 — Repetition System
**Goal:** Words repeat across sessions intelligently. The session queue mixes new and review words. Mastery state is tracked and persisted.

---

### TASK-033 · Implement mastery tracking in ProgressStore
**Size:** M | **Type:** Feature

- Extend `ProgressStore.kt` to store per-word state
- `WordProgress(wordId, masteryCount, lastSeenSession, timesAnsweredWrong)`
- `getWordProgress(wordId): WordProgress`
- `incrementMastery(wordId)` — called after a clean correct answer
- `recordWrong(wordId)` — called after a wrong answer
- `updateLastSeen(wordId, sessionNumber)`
- All stored using `multiplatform-settings` with key `progress_<wordId>`

---

### TASK-034 · Implement RepetitionEngine — session queue builder
**Size:** L | **Type:** Logic

- Create `RepetitionEngine.kt`
- `buildSessionQueue(category: String, sessionNumber: Int, sessionSize: Int): List<Word>`
- Queue composition: 60% new/learning words, 40% mastered review words
- A word with masteryCount 0 appears every session until answered correctly once
- A word with masteryCount 1–2 appears every 2–3 sessions
- A word with masteryCount 3+ appears every 7–10 sessions
- Same word never appears twice in one session
- If a word is answered wrong mid-session, re-insert it later in the same queue
- Write unit tests: verify queue composition ratios, no duplicates, wrong-word requeue

---

### TASK-035 · Wire RepetitionEngine into GameViewModel
**Size:** M | **Type:** Feature

- Replace the current simple `getNext()` call in `GameViewModel` with `RepetitionEngine.buildSessionQueue()`
- Session number increments once per app open (stored in `ProgressStore`)
- At the end of a session (10 words completed), update mastery for each word answered
- `isFirstTime` flag for `PointsEngine` now reads from `WordProgress.masteryCount == 0`

---

### TASK-036 · Show mastery state on category cards
**Size:** S | **Type:** UI

- Update `HomeScreen` category cards to show accurate mastery count
- "12 / 60 words learned" reads from `ProgressStore` — words where `masteryCount >= 3`
- Progress bar fills proportionally
- Updates immediately when returning from a game session

---

### TASK-037 · Session summary screen
**Size:** M | **Type:** UI

- After 10 words (end of session), show a simple summary before returning to HomeScreen
- "You practised 10 words today!"
- "Words you know well: X" (mastered this session)
- "Points earned this session: X"
- If a reward milestone was reached this session, show its trophy icon here too
- Single large "Home" button to return — no other navigation options

---

**Sprint 6 Done When:**
- [ ] Words reappear in later sessions based on mastery state
- [ ] Session queue correctly mixes new and review words
- [ ] Wrong words are re-queued within the same session
- [ ] Mastery counts persist across app restarts
- [ ] Session summary screen shows at end of every session
- [ ] Category card mastery counts are accurate

---

---

## 📈 Sprint 7 — Levels 2 & 3 + More Rewards
**Goal:** 4 and 5 letter words are fully playable. Level progression works. 200pt and 300pt rewards fire.

---

### TASK-038 · Implement LevelManager
**Size:** M | **Type:** Logic

- Create `LevelManager.kt`
- `getCurrentLevel(category: String): Int` — reads from `ProgressStore`
- `checkLevelUp(category: String, recentResults: List<AnswerResult>): Boolean`
  - Level 1→2: 10 words completed with fewer than 2 mistakes each
  - Level 2→3: 15 words with fewer than 3 mistakes each
  - Level 3→4: 15 words with fewer than 3 mistakes each
  - Level 4→5: 15 words with fewer than 4 mistakes each
- `levelUp(category: String)` — increments level in `ProgressStore`
- Write unit tests for each advancement threshold

---

### TASK-039 · Level-up announcement screen
**Size:** M | **Type:** UI

- When `LevelManager.checkLevelUp()` returns true at end of session, show a level-up screen before the session summary
- "You reached Level 2!" with a star burst animation
- New tile size shown as a preview ("Now you'll spell longer words!")
- Plays `level_complete.mp3`
- Auto-advances to session summary after 3 seconds

---

### TASK-040 · Adjust tile layout for 4-letter words (Level 2)
**Size:** S | **Type:** UI

- Tiles remain large and well-spaced for 4 letters — no layout changes needed
- Add Level 2 hint: the first letter slot is pre-filled and greyed out (cannot be removed)
- Pre-filled letter is not a draggable tile — it is drawn directly in the slot
- Tile pool has N-1 tiles (all letters except the first one)

---

### TASK-041 · Adjust tile layout for 5-letter words (Level 3)
**Size:** S | **Type:** UI

- No pre-filled hint for Level 3
- Add a hint button (lightbulb icon) that, when tapped once, reveals the first letter
- After the hint is used, the button becomes inactive (greyed out) for the rest of the word
- One hint per word — cannot be used twice on the same word

---

### TASK-042 · Add Level 2 content — all 6 categories
**Size:** L | **Type:** Content

- Source/create images and audio for all Level 2 (4-letter) words
- Animals: BEAR, BIRD, BULL, CRAB, DEER, DUCK, FISH, FROG, GOAT, HARE, LAMB, LION, MOLE, WOLF, WORM
- Food: BEAN, CAKE, CORN, KIWI, LIME, MILK, MINT, PEAR, PLUM, RICE, SOUP
- Colors: BLUE, GOLD, GRAY, PINK, ROSE, TEAL
- Body: BACK, BONE, CHIN, FOOT, HAIR, HAND, HEAD, HEEL, KNEE, NAIL, NECK, NOSE, SHIN, SKIN
- Home: BOOK, BOWL, COMB, DESK, DOOR, FORK, LAMP, LOCK, OVEN, SINK, SOFA
- Nature: BUSH, CAVE, HILL, LAKE, LEAF, MOON, RAIN, ROCK, SAND, SEED, SNOW, STAR, TREE, WIND
- Populate all 6 JSON files

---

### TASK-043 · Add Level 3 content — all 6 categories
**Size:** L | **Type:** Content

- Source/create images and audio for all Level 3 (5-letter) words
- Animals: CAMEL, CRANE, EAGLE, GECKO, GOOSE, HIPPO, HORSE, KOALA, MOUSE, OTTER, PANDA, SHARK, SHEEP, SNAIL, SNAKE, TIGER, WHALE
- Food: APPLE, DATES, BREAD, CANDY, GRAPE, GUAVA, LEMON, MANGO, MELON, OLIVE, ONION, PEACH, PIZZA
- Colors: BLACK, BROWN, CORAL, CREAM, GREEN, IVORY, LILAC, WHITE
- Body: ANKLE, BELLY, BRAIN, CHEEK, CHEST, ELBOW, SPINE, TEETH, THIGH, THUMB, WAIST, WRIST
- Home: BRUSH, CLOCK, COUCH, KNIFE, PHONE, PLATE, SHELF, SPOON, STOVE, TABLE, TOWEL
- Nature: CLOUD, EARTH, FLAME, FROST, GRASS, OCEAN, PLANT, RIVER, STORM, WOODS
- Populate all 6 JSON files

---

### TASK-044 · Add 200pt and 500pt milestone support
**Size:** S | **Type:** Feature

- Confirm `RewardManager` handles the default 200 and 500 point thresholds
- Both milestones use the same `RewardScreen` — same trophy animation, same "Go find Mum/Dad!" message
- Each milestone stores its own `isCollected` flag independently
- Confirm milestone 1 (100pts) collecting does not affect milestone 2 (200pts)

---

### TASK-045 · Tiered points for Levels 2 and 3
**Size:** S | **Type:** Feature

- Update `PointsEngine` to return 15pts for Level 2 and 20pts for Level 3 correct answers
- All bonus logic (first-time, perfect attempt) still applies on top
- Confirm unit tests cover the new values

---

**Sprint 7 Done When:**
- [ ] Level 2 (4-letter) and Level 3 (5-letter) words fully playable
- [ ] Level progression triggers correctly and shows level-up screen
- [ ] Level 2 hint (pre-filled first letter) works
- [ ] Level 3 hint button (reveal first letter) works
- [ ] 200pt and 500pt rewards trigger and are saved to trophy shelf
- [ ] Points award correctly at 15 and 20 per correct answer

---

---

## 🏆 Sprint 8 — Levels 4 & 5 + Streaks + All Rewards
**Goal:** 6 and 7 letter words playable. Streak bonus system works. All 4 reward milestones implemented.

---

### TASK-046 · Adjust tile layout for 6-letter words (Level 4)
**Size:** S | **Type:** UI

- Reduce tile size slightly so 6 tiles fit comfortably on screen
- Level 4 hint: single button that reveals both the first AND last letter simultaneously
- Both letters are pre-filled and locked in their slots
- Tile pool has N-2 tiles

---

### TASK-047 · Adjust tile layout for 7-letter words (Level 5)
**Size:** M | **Type:** UI

- Tile row wraps to 2 rows for 7 tiles (4 on top row, 3 on bottom row)
- Slot row is a single row of 7 smaller boxes
- Level 5 hint: reveals only the middle letter (position 4 of 7)
- One hint per word, lightbulb icon same as Level 3

---

### TASK-048 · Implement streak detection
**Size:** M | **Type:** Logic

- Track consecutive correct answers within and across sessions in `GameViewModel`
- Streak resets when a wrong tile is placed (not just when a word is answered wrong)
- `StreakState`: current streak count, `isMilestone` flag
- Milestones: 5-in-a-row = +10 bonus, 10-in-a-row = +20 bonus, 20-in-a-row = +30 bonus
- Write unit tests: streak increments, streak resets on wrong answer, bonus calculation

---

### TASK-049 · Streak flame UI
**Size:** S | **Type:** UI

- Streak flame icon appears on GameScreen after 3 correct answers in a row
- Flame grows with each subsequent correct answer (3 sizes: small, medium, large)
- At 5-in-a-row: flame pulses and a `+10 STREAK!` bubble fires
- At 10-in-a-row: flame is maximum size, `+20 STREAK!` bubble fires
- Flame disappears when streak resets

---

### TASK-050 · Add Level 4 content — all 6 categories
**Size:** L | **Type:** Content

- Source/create images and audio for all Level 4 (6-letter) words
- Animals: BADGER, DONKEY, FALCON, FERRET, JAGUAR, LIZARD, MONKEY, PARROT, PIGEON, RABBIT, SALMON, TOUCAN, TURTLE, WALRUS
- Food: ALMOND, BANANA, BUTTER, CASHEW, CELERY, CHERRY, COFFEE, GINGER, GRAPES, LENTIL, MUFFIN, NOODLE, ORANGE, PAPAYA, PEANUT, PEPPER, RAISIN, TOMATO, WAFFLE, WALNUT, YOGURT
- Colors: COBALT, COPPER, INDIGO, MAROON, ORANGE, PURPLE, SALMON, SILVER, VIOLET, YELLOW
- Body: FINGER, MUSCLE, TONGUE
- Home: BASKET, BOTTLE, BUCKET, CANDLE, CARPET, DRAWER, FRIDGE, GARAGE, GARDEN, HAMMER, KETTLE, MIRROR, PILLOW, REMOTE, SHOWER, SPONGE, TEAPOT, WINDOW
- Nature: CANYON, DESERT, FLOWER, FOREST, GEYSER, ISLAND, JUNGLE, PEBBLE, POLLEN, PUDDLE, SPRING, STREAM, SUNSET, VALLEY, WILLOW
- Populate all 6 JSON files

---

### TASK-051 · Add Level 5 content — all 6 categories
**Size:** L | **Type:** Content

- Source/create images and audio for all Level 5 (7-letter) words
- Animals: BUFFALO, DOLPHIN, GORILLA, HAMSTER, LEOPARD, LOBSTER, PANTHER, PEACOCK, PELICAN, PENGUIN, PIRANHA, ROOSTER, SPARROW, VULTURE
- Food: APRICOT, AVOCADO, CARAMEL, CHICKEN, COCONUT, CUSTARD, LETTUCE, MUSTARD, PUMPKIN, SAUSAGE, SPINACH, VANILLA
- Colors: FUCHSIA, MAGENTA, SAFFRON, SCARLET
- Body: EARDRUM, NOSTRIL, RIBCAGE, TRACHEA
- Home: BATHTUB, CABINET, CEILING, CURTAIN, DUSTBIN, HALLWAY, LANTERN, MAILBOX, OTTOMAN, TOASTER
- Nature: BEEHIVE, BLOSSOM, DROUGHT, GLACIER, MONSOON, RAINBOW, SEAWEED, TORNADO, VOLCANO, WETLAND
- Populate all 6 JSON files

---

### TASK-052 · Add 1000pt milestone support + configurable thresholds
**Size:** M | **Type:** Feature

- Confirm all 4 default milestones (100, 200, 500, 1000) fire and collect independently
- Build `RewardSetupScreen.kt` in the Settings area — parent can set a custom point threshold for each milestone
- Each milestone has a number input for the point target (min: 10, max: 9999)
- Each milestone has a text field for a private reminder note (what the parent plans to give)
- Each milestone has an ON/OFF toggle to disable it entirely
- Changes saved immediately to `multiplatform-settings`
- `RewardManager` reads live from settings so threshold changes take effect next session

---

### TASK-053 · Push notification when milestone reached (optional)
**Size:** M | **Type:** Feature

- Request notification permission from the parent during first Settings setup
- When `RewardScreen` is triggered, also fire a local push notification: "Sara just earned Reward 2! 🎉"
- Notification appears on the parent's lock screen even if the app is in the foreground
- Works on both Android (NotificationManager) and iOS (UNUserNotificationCenter)
- Can be toggled off per milestone in `RewardSetupScreen`

---

### TASK-054 · Tiered points for Levels 4 and 5
**Size:** S | **Type:** Feature

- Update `PointsEngine` to return 25pts for Level 4 and 30pts for Level 5
- Confirm all unit tests pass with the updated values

---

**Sprint 8 Done When:**
- [ ] Level 4 and Level 5 words fully playable
- [ ] Level 4 hint (first + last letter) works
- [ ] Level 5 hint (middle letter) works
- [ ] Streak detection correct — resets on wrong answer
- [ ] Streak flame UI appears and scales correctly
- [ ] Streak bonuses (+10, +20) awarded at correct thresholds
- [ ] All 4 reward milestones fire and require child confirmation
- [ ] Parent can configure milestone thresholds and reminder notes in Settings
- [ ] Push notification fires when a milestone is reached (if enabled)

---

---

## 🏆 Sprint 9 — Reward Polish + Category Master
**Goal:** Trophy shelf is polished. RewardScreen feels special. Category Master badges work. All reward interactions complete.

---

### TASK-055 · Polish RewardScreen
**Size:** M | **Type:** UI

- Final polish pass on the full-screen reward experience
- Confetti density, colours, and physics feel celebratory but not overwhelming
- Trophy illustration has a golden shimmer animation while on screen
- "Go find Mum / Dad!" text pulses gently to draw attention
- The "✓ I got my reward!" button is large, green, and bounces slightly to invite tapping
- Sound: celebratory chime plays immediately on entry, voice prompt plays 0.5s later
- Test with a real child if possible — the screen should feel exciting and clear

---

### TASK-056 · Polish Trophy Shelf on HomeScreen
**Size:** S | **Type:** UI

- Collected trophy icons have a subtle gold shimmer animation (looping, gentle)
- Uncollected trophy slots show a fill bar with the current points / target points as a visual only (no numbers)
- When a new trophy is collected and the child returns to HomeScreen, the newly earned trophy bounces in
- Tapping a collected trophy shows the collection date in a simple tooltip

---

### TASK-057 · Reward notification dot
**Size:** S | **Type:** UI

- If a reward milestone was reached during a session and the child has not yet tapped "I got my reward!", show a pulsing dot on the trophy shelf area when on HomeScreen
- This covers the case where the child exits the app before collecting (rare but possible)
- Dot disappears once the child acknowledges the reward

---

### TASK-058 · Category Master badge
**Size:** M | **Type:** Feature

- Trigger when all words in a category reach `masteryCount >= 3`
- Show a "Category Master" screen: golden star badge + category name + "You know all the [Animals] words!"
- Badge stored and shown permanently on the HomeScreen category card
- Badge has a subtle shimmer animation on the category card

---

### TASK-059 · Reward history in Progress Screen
**Size:** S | **Type:** UI

- Add a "Rewards Earned" section to the parent-facing `ProgressScreen`
- Lists each milestone with: point threshold, parent's reminder note, date collected
- If a milestone has not been reached yet, shows the threshold and current points toward it
- Helps parents plan and remember what reward they promised

---

**Sprint 9 Done When:**
- [ ] RewardScreen looks and feels polished — trophy, confetti, prompt text, chime
- [ ] "I got my reward!" button works and dismisses correctly on both platforms
- [ ] Trophy shelf on HomeScreen is polished with shimmer and bounce animations
- [ ] Pending reward notification dot appears and clears correctly
- [ ] Category Master badge triggers and persists on HomeScreen category cards
- [ ] Reward history in Progress Screen shows thresholds, notes, and collection dates

---

---

## 👨‍👩‍👧 Sprint 10 — Parent Tools + Settings
**Goal:** Parents can configure the app, define real-world rewards, view their child's progress, and reset data safely.

---

### TASK-060 · Build Settings screen with PIN lock
**Size:** M | **Type:** Feature

- Settings screen accessible from HomeScreen via a lock icon
- On first open: prompt parent to create a 4-digit PIN
- On subsequent opens: prompt to enter the PIN before showing any settings
- PIN stored in `multiplatform-settings` as a simple hash (not plaintext)
- Wrong PIN: shake animation + "Try again" message
- If PIN forgotten: "Ask a grown-up to reinstall the app"
- Settings organised into four sections: Child Profile, Reward Milestones, Session Settings, Data

---

### TASK-061 · Add child name and reward prompt settings
**Size:** S | **Type:** Feature

- Text input for the child's name (max 12 characters) — used in reward screen: "Amazing, Sara!"
- Text input for the reward prompt shown on RewardScreen (max 30 characters)
  - Default: "Go find Mum / Dad!"
  - Parent can customise: "Ask your teacher!", "Find Grandma!", etc.
- If name is blank, defaults to "Amazing!" with no name
- Both stored in `multiplatform-settings`

---

### TASK-062 · Build Reward Milestone configuration screen
**Size:** M | **Type:** Feature

- `RewardSetupScreen.kt` inside Settings
- 4 milestone rows, each with:
  - **Point target** — number input, defaults: 100 / 200 / 500 / 1000
  - **Reminder note** — text field, private to parent only (e.g. "Give a sticker", "Extra 20 min screen time") — never shown to child
  - **Active toggle** — ON means this milestone will trigger; OFF skips it silently
- Validation: each active milestone's target must be higher than the one before it
- Inline error if targets are out of order: "Milestone 2 must be higher than Milestone 1"
- Changes saved immediately to `multiplatform-settings`
- `RewardManager` reads live from settings — changes take effect from the next session onward

---

### TASK-063 · Daily session word limit setting
**Size:** S | **Type:** Feature

- Segmented control with four options: 5 / 10 / 15 / 20 words per session (default: 10)
- When the limit is reached, the session summary screen appears automatically
- Stored in `multiplatform-settings`

---

### TASK-064 · Sound control settings
**Size:** S | **Type:** Feature

- Two toggles:
  - "Word audio" — word pronunciation auto-plays on load (default ON)
  - "Sound effects" — chimes, taps, reward chime (default ON)
- Both stored in `multiplatform-settings`
- `AudioPlayer` checks these flags before every play call

---

### TASK-065 · Build parent-facing Progress Screen
**Size:** M | **Type:** UI

- Accessible from Settings only (already PIN-locked)
- Four scrollable sections:
  1. **Summary** — total lifetime points, total sessions played, total words mastered
  2. **By Category** — one row per category with progress bar (mastered / total) and current level
  3. **Word List** — every word with mastery badge (New / Learning / Mastered) and last-seen date; filterable by category
  4. **Reward History** — each milestone with point target, parent reminder note, and date collected (or "Not yet reached" with current points shown)

---

### TASK-066 · Reset controls in Settings
**Size:** S | **Type:** Feature

- "Reset word progress" — clears all mastery counts and session history; requires PIN re-entry to confirm
- "Reset points and rewards" — clears total points and all collected milestone states; requires PIN re-entry to confirm
- Both show a non-dismissible dialog: "This cannot be undone. Continue?"
- Resets are fully independent — word progress and points/rewards can each be reset separately
- After a reset, Settings screen remains open so parent can reconfigure if needed

---

### TASK-067 · Weekly summary notification (optional)
**Size:** M | **Type:** Feature

- If notifications are enabled and 7 days have passed since last summary, send a local push notification
- Message: "Sara played 5 sessions this week, learned 18 new words, and earned 210 points! 🌟"
- Tapping the notification opens the app directly to the Progress Screen
- Sent at most once per 7-day window — never duplicated
- Can be toggled off in Settings

---

**Sprint 10 Done When:**
- [ ] Settings screen is PIN-locked; PIN creation and entry both work on Android and iOS
- [ ] Child name and custom reward prompt appear correctly on RewardScreen
- [ ] All 4 reward milestones configurable: point targets, reminder notes, active toggles
- [ ] Milestone validation prevents out-of-order point targets with a clear inline error
- [ ] Session word limit respected and triggers session summary correctly
- [ ] Sound toggles silence the correct audio channels
- [ ] Progress Screen displays accurate data across all four sections
- [ ] Word list is filterable by category
- [ ] Both reset controls require PIN re-entry and confirmation before executing
- [ ] Weekly summary notification fires correctly if notifications are enabled

---

---

## 🧪 Sprint 11 — QA: Android
**Goal:** App is thoroughly tested on multiple Android devices. All known issues resolved before iOS pass.

---

### TASK-068 · Android device matrix test
**Size:** L | **Type:** QA

Test on minimum 3 devices:
- Small screen phone (5", API 24) — e.g. older Moto G
- Standard screen phone (6.1", API 33) — e.g. Pixel 6a
- Large screen / tablet (10") — e.g. Samsung Tab A

For each device check:
- [ ] All 5 word levels render correctly (no overflow, no clipping)
- [ ] Drag-and-drop is responsive and accurate
- [ ] Audio plays on load and via speaker button
- [ ] Animations run at 60fps (no jank)
- [ ] Touch targets are large enough for small fingers

---

### TASK-069 · Audio edge case testing — Android
**Size:** M | **Type:** QA

- [ ] Audio plays after phone is unlocked from screen-off
- [ ] Audio plays correctly when device is on silent/vibrate (should still play — it is a child app)
- [ ] No audio crash when navigating away mid-playback
- [ ] No double-play when word loads and speaker button tapped quickly
- [ ] Phonics sound does not interrupt word audio incorrectly

---

### TASK-070 · Points and rewards stress test
**Size:** M | **Type:** QA

- Accumulate points rapidly through all 4 milestones and confirm:
- [ ] Each milestone reward screen fires exactly once and requires child tap to dismiss
- [ ] No milestone is skipped if points jump past its threshold in a single award
- [ ] Trophy shelf on HomeScreen updates correctly after each milestone
- [ ] Points persist correctly after force-closing and reopening the app
- [ ] Parent's reminder notes are visible in Progress Screen reward history
- [ ] Toggling a milestone OFF in Settings prevents it from firing

---

### TASK-071 · Repetition engine validation
**Size:** M | **Type:** QA

- Play 10+ sessions on one category and verify:
- [ ] New words appear in early sessions
- [ ] Mastered words appear less frequently over time
- [ ] Words answered wrong are re-queued in the same session
- [ ] Same word never appears twice in one session
- [ ] Mastery counts persist and increment correctly across app restarts

---

### TASK-072 · Settings and parent tools validation
**Size:** M | **Type:** QA

- [ ] PIN creation, entry, and wrong-PIN shake all work
- [ ] Child name and custom prompt appear correctly on RewardScreen
- [ ] Milestone point targets and reminder notes save and reload correctly
- [ ] Out-of-order milestone targets show the inline validation error
- [ ] Session word limit ends sessions at the correct count
- [ ] Both reset controls require PIN re-entry and clear the correct data only

---

### TASK-073 · Fix all Android bugs found in Sprint 11
**Size:** L | **Type:** Bug Fix

- Triage all issues found in TASK-068 to TASK-072
- Prioritise: P1 (crash / data loss), P2 (broken feature), P3 (visual glitch)
- Fix and retest all P1 and P2 issues before Sprint 12 begins
- Log P3 issues as known issues for post-launch if time does not permit

---

**Sprint 11 Done When:**
- [ ] All P1 and P2 bugs resolved on Android
- [ ] Audio works correctly across all edge case scenarios
- [ ] Points, milestones, and reward screens confirmed accurate under stress test
- [ ] Repetition engine confirmed correct over 10+ sessions
- [ ] All Settings and parent tool scenarios pass

---

---

## 🍎 Sprint 12 — QA: iOS + Store Submission
**Goal:** App passes iOS QA, store assets are prepared, and both apps are submitted for review.

---

### TASK-074 · iOS device matrix test
**Size:** L | **Type:** QA

Test on minimum 2 devices:
- Small iPhone (iPhone SE, iOS 15)
- Standard iPhone (iPhone 15, iOS 17)
- Optional: iPad

For each device check:
- [ ] All 5 word levels render correctly
- [ ] Drag-and-drop works with iOS touch handling
- [ ] AVAudioPlayer audio plays correctly (no silence, no delay)
- [ ] Animations match Android quality
- [ ] Back navigation and Navigation Compose work correctly on iOS
- [ ] RewardScreen "I got my reward!" button works and milestone is marked collected
- [ ] Settings PIN and all parent tools work on iOS

---

### TASK-075 · iOS-specific audio and notification fixes
**Size:** M | **Type:** Bug Fix

- [ ] Audio plays when iOS device is on silent mode (`AVAudioSession` category set to `playback`)
- [ ] No audio session conflict with other apps running in background
- [ ] Audio resumes correctly after an interruption (phone call, Siri)
- [ ] Local push notifications fire correctly via `UNUserNotificationCenter`
- [ ] Notification permission prompt appears on first Settings open

---

### TASK-076 · Fix all iOS bugs found in Sprint 12
**Size:** L | **Type:** Bug Fix

- Same triage process as TASK-073
- Fix all P1 and P2 before submission

---

### TASK-077 · Prepare Google Play store assets
**Size:** M | **Type:** Release

- App icon: 512×512px, rounded corners, colourful child-friendly design
- Feature graphic: 1024×500px banner
- Screenshots: minimum 4 — HomeScreen, GameScreen, RewardScreen, Progress / Trophy Shelf
- Short description (80 chars): "Help your child learn English words — with picture puzzles and real rewards!"
- Full description (4000 chars max): explain the app for parents — age range, no ads, no in-app purchases, parent-controlled rewards
- Content rating: complete Google's questionnaire (target: rated E for Everyone)

---

### TASK-078 · Prepare Apple App Store assets
**Size:** M | **Type:** Release

- App icon: 1024×1024px
- Screenshots: iPhone 6.7" and iPhone 5.5" sizes (both required by Apple)
- App description matching Google Play
- Age rating: 4+ (complete Apple's age rating questionnaire)
- Privacy policy URL: required by Apple even for offline apps — create a simple one-page policy hosted on GitHub Pages or similar

---

### TASK-079 · Submit to Google Play
**Size:** S | **Type:** Release

- Create new app in Google Play Console
- Upload AAB (Android App Bundle)
- Complete store listing with assets from TASK-077
- Submit to internal test track first, validate on a fresh device, then promote to production

---

### TASK-080 · Submit to Apple App Store
**Size:** S | **Type:** Release

- Create new app record in App Store Connect
- Upload IPA via Xcode or Transporter
- Complete all metadata with assets from TASK-078
- Submit for App Review

---

**Sprint 12 Done When:**
- [ ] App passes full iOS QA with no P1 or P2 bugs
- [ ] Audio and notifications work correctly on iOS silent mode and after interruptions
- [ ] Both store listings complete, accurate, and parent-focused
- [ ] App submitted to Google Play (awaiting review)
- [ ] App submitted to Apple App Store (awaiting review)
- [ ] Both submissions approved and live ✅

---

---

## 📊 Full Task Summary

| Sprint | Tasks | Total |
|--------|-------|-------|
| Sprint 1 — Project Setup | TASK-001 to TASK-006 | 6 tasks |
| Sprint 2 — Core Game Loop | TASK-007 to TASK-013 | 7 tasks |
| Sprint 3 — Audio & Feedback | TASK-014 to TASK-020 | 7 tasks |
| Sprint 4 — Points Engine | TASK-021 to TASK-026 | 6 tasks |
| Sprint 5 — First Reward + Level 1 | TASK-027 to TASK-032 | 6 tasks |
| Sprint 6 — Repetition System | TASK-033 to TASK-037 | 5 tasks |
| Sprint 7 — Levels 2 & 3 + Rewards | TASK-038 to TASK-045 | 8 tasks |
| Sprint 8 — Levels 4 & 5 + Streaks | TASK-046 to TASK-054 | 9 tasks |
| Sprint 9 — Reward Polish + Category Master | TASK-055 to TASK-059 | 5 tasks |
| Sprint 10 — Parent Tools + Settings | TASK-060 to TASK-067 | 8 tasks |
| Sprint 11 — QA Android | TASK-068 to TASK-073 | 6 tasks |
| Sprint 12 — QA iOS + Release | TASK-074 to TASK-080 | 7 tasks |
| **Total** | | **80 tasks** |

---

*WordNest · Sprint Plan v2.0 · 12 Sprints · 12 Weeks · 80 Tasks*