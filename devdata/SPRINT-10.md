# 👨‍👩‍👧 Sprint 10 — Parent Tools + Settings
**Goal:** Parents can configure the app, define real-world rewards, view their child's progress, and reset data safely.

**Duration:** Week 10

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
- Message: "Sara played 5 sessions this week, learned 18 new words, and earned 210 points!"
- Tapping the notification opens the app directly to the Progress Screen
- Sent at most once per 7-day window — never duplicated
- Can be toggled off in Settings

---

## ✅ Sprint 10 Done When:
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

