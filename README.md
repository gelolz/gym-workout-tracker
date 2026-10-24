# Gym Pro Manager (GymTracker)

An Android app for planning workouts, browsing an exercise library, and tracking fitness goals. Built with Kotlin and Jetpack Compose, with data stored in the cloud using Firebase Firestore.

## Features

- **Workout Routines**: create, view, edit, and delete routines (title, target muscles, difficulty).
- **Exercise Library**: manage exercises with muscle group and default sets and reps.
- **Fitness Goals**: set goals with a target date and priority, and mark them completed.
- **Real-time sync**: lists update automatically when data changes in Firestore.
- **Input validation**: required fields are checked, and sets and reps must be numbers.

## Tech Stack

| Area | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Navigation | Navigation Compose |
| Architecture | MVVM (Model, Repository, ViewModel, View) |
| Database | Firebase Firestore |

## Architecture

```
Screen (Compose UI)
   |  user actions
   v
WorkoutViewModel  <-- created by WorkoutRoutineFactory
   |  CRUD calls
   v
Repositories (Routine / Exercise / Goal)
   |
   v
Firebase Firestore
```

Firestore snapshot listeners push changes back up to the ViewModel, whose Compose `State` triggers the UI to redraw.

## Project Structure

```
com.example.gymtracker
├── models
│   ├── WorkoutRoutine.kt / WorkoutRoutineRepository.kt
│   ├── ExerciseItem.kt / ExerciseItemRepository.kt
│   ├── FitnessGoal.kt / FitnessGoalRepository.kt
│   ├── WorkoutViewModel.kt
│   └── WorkoutRoutineFactory.kt
├── navigation
│   └── AppNavigation.kt
└── screens
    ├── DashboardScreen.kt
    ├── RoutineListScreen.kt / AddRoutineScreen.kt / UpdateRoutineScreen.kt
    ├── ExerciseLibraryScreen.kt / AddExerciseScreen.kt / UpdateExerciseScreen.kt
    └── GoalListScreen.kt / AddGoalScreen.kt / UpdateGoalScreen.kt
```

## Navigation Routes

| Route | Screen |
|---|---|
| `dashboard` | Home |
| `routinelist`, `addroutine`, `updateroutine/{routineid}` | Routines |
| `exerciselist`, `addexercise`, `updateexercise/{exerciseid}` | Exercises |
| `goallist`, `addgoal`, `updategoal/{goalid}` | Goals |

## Firestore Collections

| Collection | Fields |
|---|---|
| `coll_WorkoutRoutines` | `Routine Title`, `Target Muscles`, `Difficulty` |
| `coll_ExerciseItems` | `name`, `muscleGroup`, `defaultSets`, `defaultReps` |
| `coll_FitnessGoal` | `goalName`, `targetDate`, `priority`, `isCompleted` |

## Getting Started

### Prerequisites

- Android Studio (latest stable)
- An Android emulator or device
- A Firebase project

### Setup

1. Clone the repository and open it in Android Studio.
2. In the [Firebase Console](https://console.firebase.google.com), create a project and add an Android app with package name `com.example.gymtracker`.
3. Download `google-services.json` and place it in the `app/` folder.
4. Enable **Cloud Firestore** (start in test mode for development).
5. Make sure these dependencies are in your Gradle files:
   - Firebase BoM and `firebase-firestore`
   - `androidx.navigation:navigation-compose`
   - `androidx.lifecycle:lifecycle-viewmodel-compose`
   - `androidx.compose.material:material-icons-extended`
   - The `com.google.gms.google-services` plugin
6. Sync Gradle and run the app.

### Firestore Rules (development only)

```
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /{document=**} {
      allow read, write: if true;
    }
  }
}
```

> These rules are open to everyone. Use authentication-based rules before any real deployment.

## Known Limitations

- No user authentication, so all users share the same data.
- Dates and priorities are free-text fields (no date picker or dropdown).
- Firestore listeners are not explicitly removed when the ViewModel is cleared.
- Workout logs and progress charts are not implemented yet.

## Future Improvements

- Firebase Authentication with per-user data
- Date picker and dropdowns for priority and difficulty
- Link exercises to routines
- Workout history and progress tracking
- Offline support and a dark theme

## Author

Add your name, course, and school here.
