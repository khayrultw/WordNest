# 🍭 Sprint 5 — First Reward + Full Level 1 Content
**Goal:** The 100-point reward milestone fires correctly. All Level 1 words across all 6 categories are in the app.

**Duration:** Week 5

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

## ✅ Sprint 5 Done When:
- [ ] 100-point reward screen fires, shows trophy + "Go find Mum/Dad!", and waits for child to tap confirmation
- [ ] Milestone is marked as collected and does not re-trigger
- [ ] Trophy shelf on HomeScreen shows collected and uncollected milestones
- [ ] All Level 1 words across all 6 categories are playable
- [ ] HomeScreen shows all 6 category cards with real content
- [ ] Full Level 1 playtest completed on a real device

