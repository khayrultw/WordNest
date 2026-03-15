# 🏁 Sprint 1 — Project Setup
**Goal:** The project builds and runs on a real Android device and iOS simulator with empty placeholder screens.

**Duration:** Week 1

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

## ✅ Sprint 1 Done When:
- [ ] App builds and runs on Android and iOS
- [ ] Navigation between HomeScreen and GameScreen works
- [ ] `WordRepository` loads from JSON successfully
- [ ] Theme applied, no hardcoded colours anywhere

