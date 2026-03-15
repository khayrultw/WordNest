# 🧒 WordKids — Mobile Word Learning App
### A Compose Multiplatform (Kotlin) App for Young Non-English Speakers

---

## 📌 Overview

WordKids is a simple, visual mobile app designed to help young children (ages 3–7) learn English vocabulary. The child sees a picture, hears the word spoken aloud, and drags shuffled letter tiles to form the correct word. Words repeat intentionally to reinforce memory — each correct answer earns points, and reaching point milestones earns the child a real-world reward chosen by their parent. No reading ability required to play. The app targets both Android and iOS from a single Kotlin codebase using Compose Multiplatform (CMP).

---

## 🚀 Quick Start

```bash
# Clone the repository
git clone <repo-url>
cd wordkids

# Build and run on Android
./gradlew :composeApp:assembleDebug
# Or open in Android Studio / Fleet and run the androidApp target

# Build for iOS
cd iosApp
pod install   # if using CocoaPods
# Open iosApp.xcodeproj in Xcode and run on a simulator
```

**Prerequisites:** JDK 17+, Android Studio Ladybug+, Xcode 15+ (for iOS), Kotlin 2.3.10

---

## 🚫 Non-Goals

These are things the app deliberately does **not** do:

- **No internet required** — the app is fully offline after installation
- **No user accounts** — no sign-up, no login, no cloud sync
- **No ads** — zero advertising of any kind
- **No in-app purchases** — the app is completely free or a one-time purchase
- **No social features** — no leaderboards, no sharing, no multiplayer
- **No data collection** — no analytics, no tracking, no personal data sent anywhere
- **No text-heavy UI** — the child never needs to read to play

---

## 🎯 Core Game Mechanic

```
1. A picture appears on screen
2. The word is spoken aloud automatically
3. Empty letter boxes are shown below the picture
4. Shuffled letter tiles appear at the bottom
5. The child drags letters into the correct boxes
6. On correct answer → points awarded + celebration plays
7. If a point milestone is reached → reward screen fires ("Go find Mum / Dad!")
8. After 1.5 seconds → next word loads automatically
```

No menus to navigate. No instructions to read. The loop is self-explanatory from the first second.

---

## 🏗️ Tech Stack

| Component         | Technology                          |
|-------------------|-------------------------------------|
| Language          | Kotlin                              |
| UI Framework      | Compose Multiplatform (CMP)         |
| Platforms         | Android + iOS                       |
| Navigation        | Navigation Compose (Multiplatform)  |
| DI                | Koin (Multiplatform)                |
| Image Loading     | Compose Resources (bundled assets)  |
| Audio Playback    | expect/actual (MediaPlayer / AVAudioPlayer) |
| Local Storage     | Multiplatform Settings              |
| Data Format       | JSON + Kotlin Serialization         |
| Animations        | Compose animate* APIs               |
| Minimum Android   | API 31 (Android 12)                 |
| Minimum iOS       | iOS 15                              |

---

## 📁 Project Structure

```
wordkids/
├── composeApp/
│   └── src/
│       ├── commonMain/
│       │   ├── composeResources/
│       │   │   ├── files/
│       │   │   │   ├── words/
│       │   │   │   │   ├── animals.json
│       │   │   │   │   ├── food.json
│       │   │   │   │   ├── colors.json
│       │   │   │   │   ├── home.json
│       │   │   │   │   ├── body.json
│       │   │   │   │   └── nature.json
│       │   │   │   └── audio/                    ← MP3, native speaker pronunciation
│       │   │   └── drawable/                     ← PNG, 400×400px, white background
│       │   ├── kotlin/
│       │   │   ├── data/
│       │   │   │   ├── Word.kt
│       │   │   │   ├── WordRepository.kt
│       │   │   │   ├── ProgressStore.kt
│       │   │   │   └── PointsStore.kt            ← total points + milestone tracking
│       │   │   ├── di/
│       │   │   │   └── AppModule.kt              ← Koin dependency injection setup
│       │   │   ├── domain/
│       │   │   │   ├── GameEngine.kt
│       │   │   │   ├── LevelManager.kt
│       │   │   │   ├── PointsEngine.kt           ← points calculation logic
│       │   │   │   ├── RepetitionEngine.kt       ← session queue + mastery logic
│       │   │   │   └── RewardManager.kt          ← milestone detection + collected state
│       │   │   ├── ui/
│       │   │   │   ├── home/
│       │   │   │   │   └── HomeScreen.kt
│       │   │   │   ├── game/
│       │   │   │   │   ├── GameScreen.kt
│       │   │   │   │   ├── GameViewModel.kt
│       │   │   │   │   ├── PictureCard.kt
│       │   │   │   │   ├── LetterSlots.kt
│       │   │   │   │   ├── LetterTiles.kt
│       │   │   │   │   ├── PointsCounter.kt      ← animated points display
│       │   │   │   │   └── CelebrationOverlay.kt
│       │   │   │   ├── reward/
│       │   │   │   │   └── RewardScreen.kt       ← full-screen "go find mum/dad!" screen
│       │   │   │   ├── settings/
│       │   │   │   │   ├── SettingsScreen.kt     ← PIN-locked parent settings
│       │   │   │   │   └── RewardSetupScreen.kt  ← configure milestones + reminder notes
│       │   │   │   ├── progress/
│       │   │   │   │   └── ProgressScreen.kt
│       │   │   │   └── theme/
│       │   │   │       ├── Theme.kt
│       │   │   │       ├── Colors.kt
│       │   │   │       └── Typography.kt
│       │   │   └── util/
│       │   │       └── AudioPlayer.kt            ← expect declaration
│       ├── androidMain/
│       │   └── util/AudioPlayerImpl.kt           ← MediaPlayer
│       └── iosMain/
│           └── util/AudioPlayerImpl.kt           ← AVAudioPlayer
```

---

## 📊 Word Data Model

Each word entry in JSON contains:

```
id             → unique identifier
text           → the word in UPPERCASE  (e.g. "CAT")
imagePath      → filename of the picture  (e.g. "cat.png")
audioPath      → filename of the audio   (e.g. "cat.mp3")
category       → grouping label          (e.g. "animals")
level          → difficulty 1–5 based on word length
```

Each word's runtime state (stored locally, not in JSON):

```
masteryCount      → how many clean correct answers (0, 1, 2, 3+)
lastSeenSession   → session number when word was last shown
timesAnsweredWrong → total wrong attempts ever (for parent stats)
```

---

## 🔁 Word Repetition System

The same word intentionally appears multiple times across sessions. This is not a bug — it is the core learning mechanism. Repetition is how young children memorize vocabulary.

### How Repetition Works

Each word has a **mastery counter** stored locally. The app tracks how many times a word has been answered correctly without a mistake. A word is considered "mastered" after 3 clean correct answers across separate sessions.

| Mastery State    | Times Answered Correctly | Behaviour |
|------------------|--------------------------|-----------|
| New              | 0                        | Appears every session until answered correctly once |
| Learning         | 1–2                      | Appears every 2–3 sessions |
| Mastered         | 3+                       | Appears occasionally as a refresher (every 7–10 sessions) |

### Repetition Rules

- A session queue is built by the app, not chosen by the child
- The queue always mixes new words and review words (e.g. 6 new + 4 review per session)
- A word that was answered wrong is automatically added back to the queue for that same session
- The child never sees the same word twice in a row within one session
- Mastered words still appear occasionally so the child does not forget them

### Why This Matters

Seeing "CAT" five times across five sessions is more effective than seeing it once. The app uses this silently — the child just feels like they are playing, while the repetition does the teaching.

---

## 🪙 Points System

Every correct answer earns points. Points accumulate globally across all sessions and never reset (unless a parent resets them in Settings).

### Points Per Correct Answer

Points are awarded based on the word level (word length). Longer, harder words earn more points.

| Level | Word Length | Points per Correct Answer |
|-------|-------------|---------------------------|
| 1     | 3 letters   | 10 points                 |
| 2     | 4 letters   | 15 points                 |
| 3     | 5 letters   | 20 points                 |
| 4     | 6 letters   | 25 points                 |
| 5     | 7 letters   | 30 points                 |

### Bonus Points

| Situation | Bonus |
|-----------|-------|
| First-time correct (never seen this word before) | +5 bonus |
| Correct on first attempt (no wrong letters placed) | +5 bonus |
| 5 correct in a row without any mistakes | +10 streak bonus |
| 10 correct in a row without any mistakes | +20 streak bonus |

### Points Display

- A points counter is always visible in the top-left corner of the GameScreen
- When points are awarded, a small "+10" or "+15" bubble floats up from the counter and fades out
- The counter has a subtle pulse animation when points are added
- A small trophy icon sits next to the counter — it fills gradually as the child approaches the next reward milestone

---

## 🎁 Reward System

When the child reaches a point milestone, the app signals that they have earned a reward. **What the reward actually is — a sticker, a sweet, extra screen time, a small toy, or anything else — is decided entirely by the parent in Settings.** The app does not define or give the reward itself. It simply tells the child it is time to go and collect it.

This makes rewards personal, meaningful, and far more motivating than any virtual prize.

### Reward Milestones

These are the default point thresholds. Parents can adjust each threshold in Settings.

| Milestone | Default Points | Label shown to child |
|-----------|---------------|----------------------|
| Reward 1  | 100 points    | "🎉 You earned Reward 1!" |
| Reward 2  | 200 points    | "🎉 You earned Reward 2!" |
| Reward 3  | 500 points    | "🎉 You earned Reward 3!" |
| Reward 4  | 1000 points   | "🎉 You earned Reward 4!" |

Parents set up to 4 reward milestones. Each milestone has a configurable point threshold. Unused milestones are simply left blank and never trigger.

### What Happens When a Milestone is Reached

- The game pauses and a full-screen celebration screen appears
- Big confetti animation, upbeat chime plays
- Large friendly text: **"You did it! Go find Mum / Dad!"** (or the parent's chosen prompt)
- The child's name is shown if set in Settings: **"Amazing, Sara! Go find Mum!"**
- A large trophy icon is shown — no specific reward is depicted (the parent surprises the child)
- The screen stays up until the child taps a big "✓ I got my reward!" button
- Tapping the button returns to the game — the milestone is marked as collected
- A notification is sent to the parent's device if notifications are enabled (optional)

### Parent Reward Configuration (in Settings)

Parents configure each milestone in the PIN-locked Settings screen:

```
Milestone 1
  Point target:  [100]         ← editable number
  Reminder note: [A sticker]   ← private note for the parent only, never shown to child
  Active:        [ON / OFF]

Milestone 2
  Point target:  [200]
  Reminder note: [Choose a book from the shelf]
  Active:        [ON / OFF]
```

The reminder note is only visible to the parent in Settings — it helps them remember what they promised without showing the child in advance.

### Reward History

- The parent can see a full reward history in the Progress Screen: which milestones were reached, and on what date
- The child sees a simple trophy shelf on the Home screen — one trophy icon per milestone collected, no text

### Points Are Never Lost

- Wrong answers do not deduct points
- Points only go up — this keeps the experience positive and stress-free
- Parents can view total lifetime points in the Progress Screen
- Parents can reset points separately from word progress in Settings

---

## 🎮 Level System

Levels are determined purely by word length. The child does not choose a level — the app advances them automatically based on performance.

---

### Level 1 — 3-Letter Words (Starter)

**Goal:** Build confidence. Words are simple, highly visual, and universally recognizable.

**Letter tiles:** Placed in a loose horizontal row, barely shuffled (e.g. only 2 letters swapped).

**Audio:** Always plays automatically when the word loads. Tap the picture to hear again.

**Hint:** Tapping any letter tile plays the phonics sound of that letter.

**Sample words:**

| Category | Words |
|----------|-------|
| Animals  | CAT, DOG, COW, HEN, BEE, ANT, OWL, PIG, RAM, FOX |
| Food     | EGG, JAM, NUT, PEA, YAM, FIG, COD |
| Colors   | RED, TAN |
| Body     | ARM, EAR, EYE, JAW, LEG, LIP, RIB, TOE |
| Home     | BED, BOX, CUP, JUG, MAT, MOP, POT, TUB |
| Nature   | SUN, SKY, ICE, MUD, SEA, DEW |

**Advancement rule:** Complete 10 words with fewer than 2 mistakes each → unlock Level 2.

---

### Level 2 — 4-Letter Words (Beginner)

**Goal:** Introduce a second vowel and more letter variety.

**Letter tiles:** Fully shuffled, but tiles are large and well-spaced.

**Audio:** Still plays automatically. Tap picture to replay.

**Hint:** First letter is pre-filled in the first slot as a gentle guide.

**Sample words:**

| Category | Words |
|----------|-------|
| Animals  | BEAR, BIRD, BULL, CRAB, DEER, DUCK, FISH, FROG, GOAT, HARE, LAMB, LION, MOLE, MULE, WOLF, WORM |
| Food     | BEAN, CAKE, CORN, KIWI, LIME, MILK, MINT, PEAR, PLUM, RICE, SOUP, TACO |
| Colors   | BLUE, GOLD, GRAY, PINK, ROSE, TEAL |
| Body     | BACK, BONE, CHIN, FOOT, HAIR, HAND, HEAD, HEEL, KNEE, NAIL, NECK, NOSE, SHIN, SKIN, TOES |
| Home     | BOOK, BOWL, COMB, DESK, DOOR, FORK, LAMP, LOCK, OVEN, SINK, SOFA, VASE |
| Nature   | BUSH, CAVE, CLAY, HILL, LAKE, LEAF, MOON, RAIN, ROCK, ROSE, SAND, SEED, SNOW, STAR, TREE, WIND |

**Advancement rule:** Complete 15 words with fewer than 3 mistakes each → unlock Level 3.

---

### Level 3 — 5-Letter Words (Elementary)

**Goal:** Multi-syllable awareness. Child starts connecting groups of letters to sounds.

**Letter tiles:** Fully shuffled. No pre-filled hint letter.

**Audio:** Plays automatically. Child can tap the speaker icon (not the picture) to replay.

**Hint system:** One tap of a hint button reveals just the first letter.

**Sample words:**

| Category | Words |
|----------|-------|
| Animals  | CAMEL, CRANE, EAGLE, GECKO, GOOSE, HIPPO, HORSE, KOALA, LLAMA, MOUSE, OTTER, PANDA, QUAIL, RAVEN, SHARK, SHEEP, SKUNK, SNAIL, SNAKE, TIGER, WHALE |
| Food     | APPLE, DATES, BREAD, CANDY, GRAPE, GUAVA, LEMON, MANGO, MELON, OLIVE, ONION, PEACH, PIZZA, SUGAR, TOAST |
| Colors   | BLACK, BROWN, CORAL, CREAM, GREEN, IVORY, LILAC, OLIVE, PEACH, WHEAT, WHITE |
| Body     | ANKLE, BELLY, BRAIN, CHEEK, CHEST, ELBOW, SPINE, TEETH, THIGH, THUMB, WAIST, WRIST |
| Home     | BRUSH, CHAIR, CLOCK, COUCH, KNIFE, PHONE, PLATE, SHELF, SHEET, SPOON, STOVE, TABLE, TOWEL |
| Nature   | CLOUD, CORAL, EARTH, FIELD, FLAME, FLOOD, FLORA, FROST, GRASS, GROVE, OCEAN, PLANT, RIVER, SHORE, STORM, SWAMP, THORN, TRAIL, WOODS |

**Advancement rule:** Complete 15 words with fewer than 3 mistakes each → unlock Level 4.

---

### Level 4 — 6-Letter Words (Intermediate)

**Goal:** Reinforce spelling patterns. Child now forms habits around vowel placement.

**Letter tiles:** Fully shuffled. Tiles are slightly smaller to fit on screen comfortably.

**Audio:** Plays automatically on load. No auto-replay.

**Hint system:** One hint available per word — reveals the first AND last letter.

**Sample words:**

| Category | Words |
|----------|-------|
| Animals  | BADGER, DONKEY, FALCON, FERRET, GIBBON, JAGUAR, LIZARD, MONKEY, PARROT, PIGEON, RABBIT, SALMON, TOUCAN, TURTLE, WALRUS |
| Food     | ALMOND, BANANA, BUTTER, CARROT, CASHEW, CELERY, CHERRY, COFFEE, GINGER, GRAPES, LENTIL, MUFFIN, NOODLE, ORANGE, PAPAYA, PEANUT, PEPPER, RAISIN, SALMON, TOMATO, WAFFLE, WALNUT, YOGURT |
| Colors   | COBALT, COPPER, FOREST, INDIGO, MAROON, ORANGE, PURPLE, SALMON, SILVER, VIOLET, YELLOW |
| Body     | FINGER, MUSCLE, RETINA, TONGUE |
| Home     | BASKET, BOTTLE, BUCKET, CANDLE, CARPET, CLOSET, COFFEE, DRAWER, FRIDGE, GARAGE, GARDEN, HAMMER, KETTLE, MIRROR, PILLOW, REMOTE, SHOWER, SOCKET, SPONGE, TEAPOT, WINDOW |
| Nature   | CANYON, DESERT, FLOWER, FOREST, GEYSER, ISLAND, JUNGLE, PEBBLE, POLLEN, PUDDLE, SPRING, STREAM, SUNSET, VALLEY, VIOLET, WILLOW |

**Advancement rule:** Complete 15 words with fewer than 4 mistakes each → unlock Level 5.

---

### Level 5 — 7-Letter Words (Advanced)

**Goal:** Mastery of longer vocabulary. Child is now confidently spelling multi-syllable words.

**Letter tiles:** Fully shuffled. Tiles are smaller. Screen uses a 2-row layout for tiles if needed.

**Audio:** Plays once on load only. Child taps the speaker icon manually to replay.

**Hint system:** One hint available — reveals the middle letter only (harder than first/last).

**Sample words:**

| Category | Words |
|----------|-------|
| Animals  | BUFFALO, DOLPHIN, GORILLA, HAMSTER, LEOPARD, LOBSTER, PANTHER, PEACOCK, PELICAN, PENGUIN, PIRANHA, ROOSTER, SPARROW, VULTURE |
| Food     | APRICOT, AVOCADO, BISCUIT, CABBAGE, CARAMEL, CHICKEN, COCONUT, CUSTARD, LETTUCE, MUSTARD, PUMPKIN, SAUSAGE, SPINACH, VANILLA |
| Colors   | CRIMSON, FUCHSIA, MAGENTA, SAFFRON, SCARLET |
| Body     | EARDRUM, NOSTRIL, RIBCAGE, TRACHEA |
| Home     | BATHTUB, CABINET, CEILING, CURTAIN, DUSTBIN, HALLWAY, LANTERN, MAILBOX, OTTOMAN, SCANNER, SHELVES, SLIPPER, TOASTER |
| Nature   | BEEHIVE, BLOSSOM, DROUGHT, GLACIER, MINERAL, MONSOON, NETWORK, RAINBOW, SEAWEED, TORNADO, VOLCANO, WETLAND |

**Advancement rule:** Complete all words in any category → award a Category Master badge.

---

## 🔄 Game Flow (Screen by Screen)

### Screen 1 — Home / Category Select
- Displays 6 category cards (Animals, Food, Colors, Body, Home, Nature)
- Each card shows a representative image and category name
- Shows a small star count below each category (words mastered / total words)
- Points total is shown at the top of the screen with a trophy icon
- Trophy shelf below the points counter shows one trophy per reward milestone collected
- A Settings icon in the corner (for parent use only — see Settings section)

### Screen 2 — Game Screen
- Full-screen layout, landscape or portrait supported
- Top half: picture card (large, rounded, drop shadow)
- Middle: word slots (empty boxes, one per letter)
- Bottom: shuffled letter tiles (draggable)
- Top-left: live points counter with milestone progress indicator
- Top-right: speaker icon to replay word audio
- Progress dots at the bottom (words completed this session)
- A small streak flame icon appears after 3 correct in a row

### Screen 3 — Celebration Screen (between words)
- Full-screen animation plays (confetti, stars, bouncing picture)
- Points earned shown large: "+10 points!" or "+20 points! Bonus!"
- Auto-advances to next word after 1.5 seconds (or pauses if milestone hit)
- No button needed

### Screen 4 — Reward Screen (on point milestone)
- Triggers automatically when the points counter crosses a parent-configured threshold
- Full-screen confetti and trophy animation
- Large friendly text: "You did it! Go find Mum / Dad!" (or parent's configured prompt)
- Child's name shown if set in Settings: "Amazing, Sara!"
- A big trophy graphic — no specific real-world reward depicted
- Stays on screen until child taps "✓ I got my reward!" button
- Optional: sends a push notification to the parent's device
- Milestone marked as collected and game resumes

### Screen 5 — Category Complete Screen
- Shown when all words in a category at the current level are finished
- Shows a badge/star graphic + points earned this session
- Plays a special celebration sound
- "You learned X words today!" message
- Two buttons: "Play Again" and "Home"

### Screen 6 — Progress Screen (parent-facing, PIN-locked)
- Total points earned (lifetime)
- Words mastered count per category
- Full word list with mastery state (New / Learning / Mastered) and last-seen date
- Reward milestone history: which milestones were reached and when
- Parent reminder notes visible here (what reward was promised for each milestone)

---

## ✨ UX Rules

| Rule | Reason |
|------|--------|
| Audio plays automatically on every new word | Child does not need to know to tap for sound |
| No written instructions anywhere | Child may not be able to read |
| Wrong answer = gentle shake animation, no harsh sound | Avoids discouragement |
| Wrong answer never deducts points | Keeps experience positive, removes fear of trying |
| Correct answer = immediate big celebration + points bubble | Positive reinforcement |
| All buttons are large with icons, not text | Accessible for small fingers and pre-readers |
| App never shows a "Game Over" or "Failed" screen | Always moves forward, always positive |
| Session length is soft-capped at 10 words | Prevents fatigue, leaves the child wanting more |
| No timers or countdowns | No pressure, learning at own pace |
| Reward screen stays up until child taps confirmation | Ensures the child goes to the parent to collect |
| App never reveals what the reward is | Parent surprises the child — more exciting |
| Words repeat across sessions silently | Reinforces memory without the child noticing |
| Streak bonuses are visible but not pressured | Encourages consistency without causing anxiety |

---

## 🔊 Audio Requirements

- One MP3 file per word, recorded by a native English speaker
- Clear, slow, child-friendly pronunciation
- One phonics MP3 per letter of the alphabet (A says "ah", B says "buh", etc.)
- Sound effects: correct_chime.mp3, wrong_tap.mp3, points_tick.mp3, streak_bonus.mp3
- Reward chime: reward_chime.mp3 (plays on the reward milestone screen)
- Voice line: reward_prompt.mp3 — a friendly voice says "You did it! Go find Mum or Dad!"
- One celebration sound: level_complete.mp3
- All audio files stored in `composeApp/src/commonMain/composeResources/files/audio/`
- Naming convention: word lowercase, no spaces → `elephant.mp3`, `ice_cream.mp3`

---

## 🖼️ Image Requirements

- One PNG per word, 400×400px, white or transparent background
- Simple, clear, single-object illustration (no clutter)
- Child-friendly cartoon style, consistent across all images
- Naming convention: word lowercase → `elephant.png`, `ice_cream.png`
- Total estimated word images: ~426 across all levels and categories
- Trophy illustration: one large trophy PNG used on the reward milestone screen (800×800px)
- Trophy shelf icons: small trophy badge PNG used on the HomeScreen (one per milestone collected)

---

## 📦 Build Phases

---

### Phase 1 — Foundation (Weeks 1–3)

**Goal:** A working skeleton that plays the core loop end to end.

- Set up CMP project with Android + iOS targets
- Create project folder structure
- Implement Word data model and JSON loader
- Build GameScreen with static placeholder image and letters
- Implement drag-and-drop letter tiles to slots
- Implement answer checking logic
- Wire up audio playback (platform-specific)
- Add 20 Level 1 words (animals only) with images and audio
- Implement basic PointsEngine (flat 10 points per correct answer)
- Show points counter on GameScreen (non-animated for now)
- Simple correct/wrong visual feedback (color change)

**Deliverable:** A playable prototype with one category, Level 1 only, basic points visible.

---

### Phase 2 — Core Polish (Weeks 4–5)

**Goal:** The experience feels complete and enjoyable. Points and first reward milestone working.

- Add celebration animation on correct answer (scale bounce + confetti)
- Add wrong answer shake animation (no point deduction)
- Add auto-advance to next word after 1.5 seconds
- Add speaker icon for manual audio replay
- Add phonics sound on letter tap
- Add animated points bubble (+10 floats up on correct answer)
- Add trophy progress indicator next to points counter
- Implement first reward milestone (100 points → RewardScreen fires)
- Build RewardScreen with trophy animation + "Go find Mum / Dad!" prompt
- Add progress dots at the bottom of game screen
- Complete all Level 1 words across all 6 categories (60 words)
- Design and implement HomeScreen with category cards and points total

**Deliverable:** Full Level 1 with animated points and the 100-point reward milestone working.

---

### Phase 3 — Levels 2 and 3 (Weeks 6–7)

**Goal:** App covers 3–5 letter words, progression and repetition system works, more rewards active.

- Implement LevelManager — tracks progress per category
- Implement auto-level-up logic based on advancement rules
- Implement RepetitionEngine — session queue builder with mastery tracking
- Add hint system (Level 2: pre-filled first letter, Level 3: hint button)
- Adjust tile size and layout for 4-letter and 5-letter words
- Implement tiered points (Level 2 = 15pts, Level 3 = 20pts)
- Implement bonus points (first-time correct, perfect attempt)
- Add 200-point reward milestone support
- Build trophy shelf on HomeScreen (collected vs. uncollected milestones)
- Add all Level 2 words across 6 categories (~90 words + audio + images)
- Add all Level 3 words across 6 categories (~100 words + audio + images)
- Add Category Complete screen with badge and session points summary

**Deliverable:** 3 levels fully playable, repetition working, 200-point reward milestone active.

---

### Phase 4 — Levels 4 and 5 (Weeks 8–9)

**Goal:** App covers 6–7 letter words, full content library complete, all rewards and streaks working.

- Add Level 4 and Level 5 word content (~90 + 80 words with audio + images)
- Adjust tile layout for 6–7 letter words (smaller tiles, 2-row tile layout if needed)
- Implement Level 4 hint (first + last letter revealed)
- Implement Level 5 hint (middle letter revealed)
- Implement tiered points (Level 4 = 25pts, Level 5 = 30pts)
- Implement streak detection and streak bonus points (+10 at 5-in-a-row, +20 at 10-in-a-row)
- Add streak flame icon to GameScreen
- Add remaining reward milestones: 500pts and 1000pts
- Build parent reward configuration screen (RewardSetupScreen)
- Add Category Master badge for completing all words in a category
- Add ProgressScreen with per-word mastery tracking and lifetime points
- Implement ProgressStore to persist all state across sessions

**Deliverable:** All 5 levels, all rewards, all bonuses, full content library complete.

---

### Phase 5 — Parent Tools + Settings (Week 10)

**Goal:** Give parents visibility and control over learning and rewards.

- Add Settings screen (PIN-locked)
- Parental controls: set daily session word limit (5, 10, 15, 20)
- Parental controls: enable/disable sound effects separately from word audio
- Parental controls: reset progress for a category or all categories
- Parental controls: reset points (separate from progress reset)
- Parental controls: enter child's name for personalised reward messages ("Amazing, Sara!")
- ProgressScreen: list of mastered words with dates
- ProgressScreen: total lifetime points and rewards earned summary
- Optional: simple weekly summary ("Sara learned 14 new words and earned 210 points this week!")

**Deliverable:** Complete app, parent-ready.

---

### Phase 6 — QA + Release (Week 11–12)

**Goal:** Ship to both stores.

- Test on Android phones: small screen (5"), medium (6"), tablet (10")
- Test on iOS: iPhone SE, iPhone 15, iPad
- Test audio playback on both platforms
- Verify drag-and-drop on both platforms
- Accessibility check: font sizes, touch target sizes (minimum 48×48dp)
- Performance check: no lag on letter drag, no audio delay
- Prepare app store assets: icon, screenshots, description
- Submit to Google Play (Android)
- Submit to Apple App Store (iOS)

---

## 📝 Content Summary (All Levels)

| Level | Word Length | Words per Category | Total Words |
|-------|-------------|-------------------|-------------|
| 1     | 3 letters   | ~10               | ~60         |
| 2     | 4 letters   | ~15               | ~90         |
| 3     | 5 letters   | ~18               | ~108        |
| 4     | 6 letters   | ~15               | ~90         |
| 5     | 7 letters   | ~13               | ~78         |
| **Total** | —       | —                 | **~426**    |

Each word requires: 1 image file + 1 audio file + 1 JSON entry.

---

## 🧩 Dependencies (libs.versions.toml)

```toml
[versions]
agp = "9.1.0"
kotlin = "2.3.10"
compose-multiplatform = "1.10.2"
androidx-lifecycle = "2.9.6"
koin = "4.1.1"
koinComposeMultiplatform = "4.1.1"
navigationCompose = "2.9.2"
lifecycleViewModel = "2.10.0"
kotlinx-coroutines = "1.10.2"
multiplatform-settings = "1.1.1"         # to be added
kotlinx-serialization = "1.7.3"          # to be added

[libraries]
koin-core = { module = "io.insert-koin:koin-core", version.ref = "koin" }
koin-compose = { module = "io.insert-koin:koin-compose", version.ref = "koinComposeMultiplatform" }
koin-compose-viewmodel = { module = "io.insert-koin:koin-compose-viewmodel", version.ref = "koinComposeMultiplatform" }
navigation-compose = { module = "org.jetbrains.androidx.navigation:navigation-compose", version.ref = "navigationCompose" }
multiplatform-settings = { module = "com.russhwolf:multiplatform-settings", version.ref = "multiplatform-settings" }
kotlinx-serialization-json = { module = "org.jetbrains.kotlinx:kotlinx-serialization-json", version.ref = "kotlinx-serialization" }
kotlinx-coroutines-core = { module = "org.jetbrains.kotlinx:kotlinx-coroutines-core", version.ref = "kotlinx-coroutines" }
```

---

## 🗓️ Timeline Summary

| Phase | Focus                        | Duration  |
|-------|------------------------------|-----------|
| 1     | Foundation & prototype       | 3 weeks   |
| 2     | Polish + full Level 1        | 2 weeks   |
| 3     | Levels 2 and 3               | 2 weeks   |
| 4     | Levels 4 and 5               | 2 weeks   |
| 5     | Parent tools & settings      | 1 week    |
| 6     | QA & store submission        | 2 weeks   |
| **Total** |                          | **12 weeks** |

---

## ✅ Definition of Done

- [ ] All 5 levels playable (3–7 letter words)
- [ ] All 6 categories with full word content
- [ ] Audio plays on every word load
- [ ] Drag-and-drop works reliably on Android and iOS
- [ ] Correct answer triggers celebration animation, sound, and points award
- [ ] Wrong answer never deducts points
- [ ] Points counter visible and animates on every correct answer
- [ ] Streak bonus triggers correctly at 5 and 10 in a row
- [ ] All 4 reward milestones trigger at correct point thresholds
- [ ] Reward screen shows trophy + "Go find Mum / Dad!" and waits for child confirmation
- [ ] Trophy shelf on HomeScreen shows collected and uncollected milestones
- [ ] Parent can configure milestone thresholds and reminder notes in Settings
- [ ] Word repetition system surfaces review words across sessions
- [ ] Progress and points persist across app restarts
- [ ] Parent settings screen accessible via PIN
- [ ] Child name personalisation works in reward messages
- [ ] App tested on at least 3 Android devices and 2 iOS devices
- [ ] Submitted and approved on Google Play and Apple App Store

---

## 🗺️ Feature Roadmap (Post-Launch)

Features to consider after the initial 12-week release:

| Priority | Feature | Description |
|----------|---------|-------------|
| 🔴 High | **Multi-child profiles** | Parents with multiple children can switch profiles without losing progress |
| 🔴 High | **Multi-language UI** | Translate UI prompts and reward text into the child's native language (Arabic, Bengali, Spanish, etc.) |
| 🟡 Medium | **Word-of-the-Day** | One bonus word per day with extra points — drives daily engagement |
| 🟡 Medium | **Reverse mode (Word → Image)** | Show a spelled word, child picks the correct image from 4 options |
| 🟡 Medium | **Progress export (PDF/email)** | Parents can email a weekly progress report to themselves or a teacher |
| 🟡 Medium | **Tablet-optimized layout** | Side-by-side picture + tiles layout for tablets/iPads |
| 🟡 Medium | **Dark mode / Night theme** | Softer colours for evening use |
| 🟢 Low | **Letter tracing mode** | After spelling a word, child traces the letters with their finger on screen |
| 🟢 Low | **Sentence mode (Level 6+)** | Child arranges word tiles to form simple sentences ("THE CAT IS BIG") |
| 🟢 Low | **Ambient sounds toggle** | Soft, calming nature sounds during gameplay (toggleable by parent) |
| 🟢 Low | **App lock / Kiosk mode** | Prevent child from exiting the app accidentally |

---

## 📦 Content Pipeline Strategy

The app requires ~426 images + ~426 audio files + 26 phonics files + sound effects. This is the largest production risk.

| Asset Type | Source Strategy | Estimated Time |
|------------|---------------|----------------|
| Word images (426×) | AI-generated (DALL·E / Midjourney) with manual quality review, consistent cartoon style | 2–3 weeks |
| Word audio (426×) | Text-to-speech (Google Cloud TTS or Amazon Polly, child-friendly voice) with manual review | 1 week |
| Phonics audio (26×) | Manually recorded or sourced from open educational resources | 1–2 days |
| Sound effects (6×) | Free SFX libraries (freesound.org, mixkit.co) | 1 day |
| Trophy illustration | Single AI-generated or commissioned illustration | 1 day |

**Bundle size estimate:** ~426 PNG images (400×400px, ~50KB each ≈ 21MB) + ~426 MP3 files (~30KB each ≈ 13MB) + phonics + SFX ≈ **~40MB total**. Well within mobile app size norms.

---

*Built with Compose Multiplatform · Kotlin · Designed for children ages 3–7 · v1.1*
