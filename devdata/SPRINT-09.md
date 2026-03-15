# 🌟 Sprint 9 — Reward Polish + Category Master
**Goal:** Trophy shelf is polished. RewardScreen feels special. Category Master badges work. All reward interactions complete.

**Duration:** Week 9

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

## ✅ Sprint 9 Done When:
- [ ] RewardScreen looks and feels polished — trophy, confetti, prompt text, chime
- [ ] "I got my reward!" button works and dismisses correctly on both platforms
- [ ] Trophy shelf on HomeScreen is polished with shimmer and bounce animations
- [ ] Pending reward notification dot appears and clears correctly
- [ ] Category Master badge triggers and persists on HomeScreen category cards
- [ ] Reward history in Progress Screen shows thresholds, notes, and collection dates

