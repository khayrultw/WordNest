# 🧪 Sprint 11 — QA: Android
**Goal:** App is thoroughly tested on multiple Android devices. All known issues resolved before iOS pass.

**Duration:** Week 11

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

## ✅ Sprint 11 Done When:
- [ ] All P1 and P2 bugs resolved on Android
- [ ] Audio works correctly across all edge case scenarios
- [ ] Points, milestones, and reward screens confirmed accurate under stress test
- [ ] Repetition engine confirmed correct over 10+ sessions
- [ ] All Settings and parent tool scenarios pass

