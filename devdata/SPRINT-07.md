# 📈 Sprint 7 — Levels 2 & 3 + More Rewards
**Goal:** 4 and 5 letter words are fully playable. Level progression works. 200pt and 500pt rewards fire.

**Duration:** Week 7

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

## ✅ Sprint 7 Done When:
- [ ] Level 2 (4-letter) and Level 3 (5-letter) words fully playable
- [ ] Level progression triggers correctly and shows level-up screen
- [ ] Level 2 hint (pre-filled first letter) works
- [ ] Level 3 hint button (reveal first letter) works
- [ ] 200pt and 500pt rewards trigger and are saved to trophy shelf
- [ ] Points award correctly at 15 and 20 per correct answer

