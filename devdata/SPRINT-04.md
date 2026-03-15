# 🪙 Sprint 4 — Points Engine
**Goal:** Points are awarded on correct answers, displayed on screen with animation, and persisted between sessions.

**Duration:** Week 4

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

## ✅ Sprint 4 Done When:
- [ ] Correct answer awards points based on level
- [ ] First-time and perfect attempt bonuses awarded correctly
- [ ] Floating bubble animation plays on every points award
- [ ] Candy jar fill indicator updates toward next milestone
- [ ] Points persist across app restarts
- [ ] Points total visible on both HomeScreen and GameScreen

