# 🍎 Sprint 12 — QA: iOS + Store Submission
**Goal:** App passes iOS QA, store assets are prepared, and both apps are submitted for review.

**Duration:** Week 12

---

### TASK-074 · iOS device matrix test
**Size:** L | **Type:** QA

Test on minimum 2 devices:
- Small iPhone (iPhone SE, iOS 15)
- Standard iPhone (iPhone 15, iOS 17)
- Optional: iPad

For each device check:
- [ ] All 5 word levels render correctly
- [ ] Drag-and-drop works with iOS touch handling
- [ ] AVAudioPlayer audio plays correctly (no silence, no delay)
- [ ] Animations match Android quality
- [ ] Back navigation and Navigation Compose work correctly on iOS
- [ ] RewardScreen "I got my reward!" button works and milestone is marked collected
- [ ] Settings PIN and all parent tools work on iOS

---

### TASK-075 · iOS-specific audio and notification fixes
**Size:** M | **Type:** Bug Fix

- [ ] Audio plays when iOS device is on silent mode (`AVAudioSession` category set to `playback`)
- [ ] No audio session conflict with other apps running in background
- [ ] Audio resumes correctly after an interruption (phone call, Siri)
- [ ] Local push notifications fire correctly via `UNUserNotificationCenter`
- [ ] Notification permission prompt appears on first Settings open

---

### TASK-076 · Fix all iOS bugs found in Sprint 12
**Size:** L | **Type:** Bug Fix

- Same triage process as TASK-073
- Fix all P1 and P2 before submission

---

### TASK-077 · Prepare Google Play store assets
**Size:** M | **Type:** Release

- App icon: 512×512px, rounded corners, colourful child-friendly design
- Feature graphic: 1024×500px banner
- Screenshots: minimum 4 — HomeScreen, GameScreen, RewardScreen, Progress / Trophy Shelf
- Short description (80 chars): "Help your child learn English words — with picture puzzles and real rewards!"
- Full description (4000 chars max): explain the app for parents — age range, no ads, no in-app purchases, parent-controlled rewards
- Content rating: complete Google's questionnaire (target: rated E for Everyone)

---

### TASK-078 · Prepare Apple App Store assets
**Size:** M | **Type:** Release

- App icon: 1024×1024px
- Screenshots: iPhone 6.7" and iPhone 5.5" sizes (both required by Apple)
- App description matching Google Play
- Age rating: 4+ (complete Apple's age rating questionnaire)
- Privacy policy URL: required by Apple even for offline apps — create a simple one-page policy hosted on GitHub Pages or similar

---

### TASK-079 · Submit to Google Play
**Size:** S | **Type:** Release

- Create new app in Google Play Console
- Upload AAB (Android App Bundle)
- Complete store listing with assets from TASK-077
- Submit to internal test track first, validate on a fresh device, then promote to production

---

### TASK-080 · Submit to Apple App Store
**Size:** S | **Type:** Release

- Create new app record in App Store Connect
- Upload IPA via Xcode or Transporter
- Complete all metadata with assets from TASK-078
- Submit for App Review

---

## ✅ Sprint 12 Done When:
- [ ] App passes full iOS QA with no P1 or P2 bugs
- [ ] Audio and notifications work correctly on iOS silent mode and after interruptions
- [ ] Both store listings complete, accurate, and parent-focused
- [ ] App submitted to Google Play (awaiting review)
- [ ] App submitted to Apple App Store (awaiting review)
- [ ] Both submissions approved and live ✅

