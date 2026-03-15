# 🔁 Sprint 6 — Repetition System
**Goal:** Words repeat across sessions intelligently. The session queue mixes new and review words. Mastery state is tracked and persisted.

**Duration:** Week 6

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

## ✅ Sprint 6 Done When:
- [ ] Words reappear in later sessions based on mastery state
- [ ] Session queue correctly mixes new and review words
- [ ] Wrong words are re-queued within the same session
- [ ] Mastery counts persist across app restarts
- [ ] Session summary screen shows at end of every session
- [ ] Category card mastery counts are accurate

