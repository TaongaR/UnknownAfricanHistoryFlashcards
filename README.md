### Purpose

This app helps users study “Unknown African History” with a simple, focused flashcard quiz flow. It presents flashcard questions, captures answers, gives immediate feedback per card, tallies a final score, and lets users review every question with correct answers. The app’s goals are learning, retention, quick self-assessment, and easy review for learners and community educators.

---

### Key features

- **Welcome screen** with app description and a Start button.  
- **Flashcard question screen** showing one question at a time, two answer buttons, immediate feedback, and a Next button.  
- **Score screen** that displays total correct answers and personalized feedback (e.g., “Great Job!” or “Keep Trying!”).  
- **Review screen** listing all flashcards with the correct answers.  
- Local question source (Kotlin list) with clear separation so questions can later be migrated to JSON, database, or remote API.  
- Git version control and automated CI via GitHub Actions for build checks.

---

### Design considerations

#### User experience and flow
- **Single-focus cards:** Present one question per screen to reduce cognitive load and encourage active recall.  
- **Immediate feedback:** Notify learners instantly whether an answer is correct and show the correct choice when incorrect. This reinforces learning on the spot.  
- **Linear progression:** Users progress through a deterministic sequence of cards; the Next button prevents accidental skipping and allows reflection.  
- **Review path:** After the quiz, users can review cards with correct answers to reinforce mistakes.

#### Accessibility and inclusivity
- **Large touch targets:** Buttons sized for comfortable tapping on mobile devices.  
- **High contrast feedback:** Use distinct color and textual feedback for correct (green) and incorrect (red) responses to assist color-blind users; pair colors with explicit text.  
- **Screen reader support:** Use contentDescription and accessible string resources for interactive elements so TalkBack/VoiceOver reads question text and button labels.  
- **Font scaling:** Use sp units and reflow-friendly layouts so system font-size changes are respected.  
- **Language and localization:** Keep strings in strings.xml to enable translations (e.g., isiZulu, Afrikaans).

#### Visual and cultural design
- **Respectful theming:** Use a neutral, respectful color palette inspired by African heritage (earth tones, accent greens/ochres) while ensuring accessibility contrast ratios.  
- **Culturally sensitive content:** Validate question text and phrasing with subject-matter experts and community stakeholders before publishing.

#### Data model and app state
- **Question model:** Lightweight data class (id, text, optionA, optionB, correctIsA) for clarity and easy serialization.  
- **Session state:** In-memory counters for currentIndex, score, and per-question answer flags. Persist minimal state across orientation changes (ViewModel or savedInstanceState).  
- **Persistence plan (optional):** For progress tracking across sessions, use Room or simple JSON in internal storage; design schema for future sync with a backend.

#### Architecture and maintainability
- **Separation of concerns:** UI (Activities/Fragments) separate from data model and question provider.  
- **Scalable question provider:** Abstract the question source so you can swap the in-app list for JSON, local DB, or network provider with minimal UI changes.  
- **Testability:** Keep quiz logic (score calculation, correctness determination, feedback messages) in unit-testable classes (ViewModel or plain Kotlin classes).

---

### Implementation outline

#### Project layout (recommended)
- app/
  - src/main/java/com/example/unknownafricanhistory/
    - models/Question.kt
    - ui/WelcomeActivity.kt
    - ui/QuizActivity.kt
    - ui/ScoreActivity.kt
    - ui/ReviewActivity.kt
    - adapters/ReviewAdapter.kt
    - data/QuestionProvider.kt
  - src/main/res/layout/
    - activity_welcome.xml
    - activity_quiz.xml
    - activity_score.xml
    - activity_review.xml
    - item_review.xml
  - AndroidManifest.xml
- .github/workflows/android-ci.yml
- README.md

#### Core technical decisions
- **Language:** Kotlin (concise, modern, Android-first).  
- **UI primitives:** Activities and XML layouts for straightforward navigation; consider migrating to single-Activity with Fragments if the app grows.  
- **State management:** Use ViewModel + LiveData for quiz state to survive configuration changes; the initial implementation can use savedInstanceState for simplicity.  
- **Lists:** RecyclerView for the Review screen to scale to many flashcards.  
- **Testing:** Unit tests for scoring/feedback logic, instrumentation tests for navigation and critical UI flows.

#### Example scoring/feedback rules
- Compute percentage: (score / total) * 100  
- Feedback tiers:
  - >= 80%: “Great Job! You know a lot about Unknown African History.”  
  - 50–79%: “Nice work! A little more study will make you stronger.”  
  - < 50%: “Keep Trying! Review the flashcards and try again.”

---

### GitHub and GitHub Actions utilisation

#### GitHub repository workflow
- **Repository structure:** Push the Android Studio project root to a GitHub repository. Include a clear README describing purpose, build steps, and testing instructions.  
- **Branch strategy:** Use main for stable builds, create feature branches (feature/questions, feature/ui, fix/*) and open pull requests for reviews.  
- **Protect main:** Enable branch protection rules that require passing CI checks and at least one review before merge.

#### GitHub Actions CI
- **Purpose:** Automatically build the app on push and PRs to catch compile errors, dependency issues, and basic linting problems before merging.  
- **What to run:** Gradle build, unit tests, lint. Optionally run instrumented tests on hosted emulators (cost and complexity increase).  
- **Sample workflow (android-ci.yml)**

```yaml
name: Android CI

on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - name: Set up JDK 17
        uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: 17

      - name: Cache Gradle packages
        uses: actions/cache@v4
        with:
          path: |
            ~/.gradle/caches
            ~/.gradle/wrapper
          key: ${{ runner.os }}-gradle-${{ hashFiles('**/*.gradle*', '**/gradle-wrapper.properties') }}
          restore-keys: |
            ${{ runner.os }}-gradle-

      - name: Build with Gradle
        run: ./gradlew assembleDebug --no-daemon

      - name: Run unit tests
        run: ./gradlew testDebugUnitTest --no-daemon

      - name: Run lint
        run: ./gradlew lintDebug --no-daemon
```

#### Additional CI considerations
- **Secrets:** If you later add deploy steps (e.g., upload to Google Play), store API keys and service account credentials in GitHub Secrets and use actions that safely reference them.  
- **Badge:** Add a CI status badge to README to show build health.  
- **Automation:** Add workflows to run dependency updates, static analysis, and to auto-format code (ktlint) where useful.

---

### Release, maintenance, and next steps

- **Content validation:** Have historians or community partners review question content for accuracy and sensitivity.  
- **Localization:** Extract all display strings to strings.xml and add translations for target languages.  
- **Analytics and feedback:** Add optional anonymized usage logging or in-app feedback to measure learning outcomes (respect privacy and consent).  
- **Persistence and user accounts:** If you want progress tracking across devices, add user sign-in and backend sync; otherwise persist local progress with Room.  
- **Enhancements:** Add categories, timed quizzes, spaced repetition scheduling (SM-2), audio pronunciations, images per card, or shareable progress badges.  
- **Testing:** Create unit tests for scoring and UI tests for flows; use CI to run them on PRs.

---

### Concise checklist to complete the project

- [ ] Create Android Studio project (Empty Activity, Kotlin).  
- [ ] Replace MainActivity with WelcomeActivity and add Quiz, Score, Review activities.  
- [ ] Add XML layouts and RecyclerView adapter for Review.  
- [ ] Implement Question model and QuestionProvider abstraction.  
- [ ] Add ViewModel for quiz state and handle configuration changes.  
- [ ] Initialize Git, push to GitHub, create README.  
- [ ] Add GitHub Actions workflow to build, test, and lint.  
- [ ] Validate content with experts, add localization, and implement accessibility checks.

---
Referances:
https://github.com/Native-Apps-Android-HOGENT/Lesson-1-diceroller/blob/7755ca69ac06ee57d016216d0309a9a56769dbc7/slides/slides.md
https://github.com/flchaux/xamarin-docs.fr-fr/blob/2f25cf4a34bafe91b3613284b11c78c321517d27/docs/android/user-interface/controls/card-view.md
https://github.com/chenglei1986/NavigationBar/blob/b6bdab0866460c1a21ac2ba9f428c14b2c6b7ea1/README.md

Project structure
• 	app
• 	src
• 	main
• 	java/com/example/unknownafricanhistory
• 	models
• 	Question.kt
• 	ui
• 	WelcomeActivity.kt
• 	QuizActivity.kt
• 	ScoreActivity.kt
• 	ReviewActivity.kt
• 	res
• 	layout
• 	activity_welcome.xml
• 	activity_quiz.xml
• 	activity_score.xml
• 	activity_review.xml
• 	item_review.xml
• 	values
• 	strings.xml
• 	colors.xml
• 	styles.xml
• 	AndroidManifest.xml
• 	build.gradle
• 	build.gradle
• 	settings.gradle
• 	.github
• 	workflows
• 	android-ci.yml
• 	README.md
