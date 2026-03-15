# 🏆 Sprint 8 — Levels 4 & 5 + Streaks + All Rewards
**Goal:** 6 and 7 letter words playable. Streak bonus system works. All 4 reward milestones implemented.

**Duration:** Week 8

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
- When `RewardScreen` is triggered, also fire a local push notification: "Sara just earned Reward 2!"
- Notification appears on the parent's lock screen even if the app is in the foreground
- Works on both Android (NotificationManager) and iOS (UNUserNotificationCenter)
- Can be toggled off per milestone in `RewardSetupScreen`

---

### TASK-054 · Tiered points for Levels 4 and 5
**Size:** S | **Type:** Feature

- Update `PointsEngine` to return 25pts for Level 4 and 30pts for Level 5
- Confirm all unit tests pass with the updated values

---

## ✅ Sprint 8 Done When:
- [ ] Level 4 and Level 5 words fully playable
- [ ] Level 4 hint (first + last letter) works
- [ ] Level 5 hint (middle letter) works
- [ ] Streak detection correct — resets on wrong answer
- [ ] Streak flame UI appears and scales correctly
- [ ] Streak bonuses (+10, +20) awarded at correct thresholds
- [ ] All 4 reward milestones fire and require child confirmation
- [ ] Parent can configure milestone thresholds and reminder notes in Settings
- [ ] Push notification fires when a milestone is reached (if enabled)

