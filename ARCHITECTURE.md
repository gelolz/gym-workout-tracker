# Gym Pro Manager: Architecture

This document describes how the app is structured, how data flows through it, and the reasoning behind the main design decisions.

## 1. Overview

Gym Pro Manager is a single-module Android app written in Kotlin. The UI is built entirely with Jetpack Compose (Material 3). Data is stored in Firebase Cloud Firestore. The code follows the **MVVM** (Model-View-ViewModel) pattern with a **Repository** layer between the ViewModel and the database.

## 2. Layered Architecture

```mermaid
flowchart TD
    subgraph View["View layer (screens package)"]
        D[DashboardScreen]
        R[Routine screens: List / Add / Update]
        E[Exercise screens: Library / Add / Update]
        G[Goal screens: List / Add / Update]
    end

    NAV[AppNavigation / NavHost]

    subgraph VM["ViewModel layer"]
        F[WorkoutRoutineFactory]
        V[WorkoutViewModel]
    end

    subgraph Repo["Repository layer"]
        RR[WorkoutRoutineRepository]
        ER[ExerciseItemRepository]
        GR[FitnessGoalRepository]
    end

    DB[(Firebase Firestore)]

    NAV --> View
    View -->|user actions| V
    V -->|State: routine, exercise, goal| View
    F -->|creates| V
    V --> RR
    V --> ER
    V --> GR
    RR --> DB
    ER --> DB
    GR --> DB
    DB -->|snapshot listener| Repo
    Repo -->|callback| V
```

| Layer | Responsibility | Files |
|---|---|---|
| **Model** | Plain data classes describing each entity | `WorkoutRoutine`, `ExerciseItem`, `FitnessGoal` |
| **Repository** | The only code that talks to Firestore (add, read, update, delete) | `WorkoutRoutineRepository`, `ExerciseItemRepository`, `FitnessGoalRepository` |
| **ViewModel** | Holds UI state and forwards user actions to the repositories | `WorkoutViewModel`, `WorkoutRoutineFactory` |
| **View** | Composable screens that display state and capture input | `screens/*` |
| **Navigation** | Maps route names to screens and creates the shared ViewModel | `AppNavigation` |

**Rule:** each layer only talks to the layer directly beneath it. Screens never call Firestore, and repositories never touch UI.

## 3. Package Structure

```
com.example.gymtracker
├── models        Data classes, repositories, ViewModel, factory
├── navigation    AppNavigation (NavHost and routes)
└── screens       All Compose screens
```

### 3.1 Data Model (ERD)

```mermaid
erDiagram
    WORKOUT_ROUTINE {
        string id PK "Firestore document ID"
        string title "Routine Title"
        string targetMuscle "Target Muscles"
        string difficulty
    }
    EXERCISE_ITEM {
        string id PK "Firestore document ID"
        string name
        string muscleGroup
        int defaultSets
        int defaultReps
    }
    FITNESS_GOAL {
        string id PK "Firestore document ID"
        string goalName
        string targetDate "YYYY-MM-DD"
        string priority "Low / Medium / High"
        boolean isCompleted
    }
```

| Entity | Firestore collection |
|---|---|
| `WORKOUT_ROUTINE` | `coll_WorkoutRoutines` |
| `EXERCISE_ITEM` | `coll_ExerciseItems` |
| `FITNESS_GOAL` | `coll_FitnessGoal` |

The three entities are independent: there are no foreign keys or references between collections. See `DATABASE_SCHEMA.md` for field-level details.

## 4. Data Flow

### Reading data (live updates)

```mermaid
sequenceDiagram
    participant UI as List Screen
    participant VM as WorkoutViewModel
    participant Repo as Repository
    participant FS as Firestore

    VM->>Repo: init { getExercise() }
    Repo->>FS: addSnapshotListener()
    FS-->>Repo: snapshot (initial + every change)
    Repo-->>VM: onResult(List<ExerciseItem>)
    VM->>VM: _exercise.value = list
    VM-->>UI: State changes, recomposition
```

The listener is registered once when the ViewModel is created. Any later change in Firestore triggers the callback again, so the UI updates without a manual refresh.

### Writing data (example: add an exercise)

```mermaid
sequenceDiagram
    participant UI as AddExerciseScreen
    participant VM as WorkoutViewModel
    participant Repo as ExerciseItemRepository
    participant FS as Firestore

    UI->>UI: validate input
    UI->>VM: addExercise(name, group, sets, reps)
    VM->>Repo: addExercise(ExerciseItem)
    Repo->>FS: collection.add(map)
    FS-->>Repo: success
    FS-->>Repo: snapshot listener fires with new list
    Repo-->>VM: onResult(updated list)
    VM-->>UI: list screen shows the new item
```

Updates and deletes follow the same path, using `document(id).set(...)` and `document(id).delete()`.

## 5. State Management

- `WorkoutViewModel` exposes three read-only `State<List<...>>` values: `routine`, `exercise`, and `goal`.
- Each is backed by a private `mutableStateOf`, which is written only inside the ViewModel.
- Composables read `viewModel.x.value`, so Compose recomposes automatically when the list changes.
- Form fields use local `remember { mutableStateOf(...) }` inside each screen. Update screens use `remember(item)` so the fields re-initialize once the item loads from Firestore.

## 6. Navigation

`AppNavigation` creates one `NavController` and one `WorkoutViewModel` (via `WorkoutRoutineFactory`), then passes the same ViewModel to every screen. This is why a change made on one screen is immediately visible on the others.

```mermaid
flowchart LR
    DASH[dashboard] --> RL[routinelist]
    DASH --> EL[exerciselist]
    DASH --> GL[goallist]

    RL --> AR[addroutine]
    RL --> UR["updateroutine/{routineid}"]
    EL --> AE[addexercise]
    EL --> UE["updateexercise/{exerciseid}"]
    GL --> AG[addgoal]
    GL --> UG["updategoal/{goalid}"]
```

Update routes pass the item's Firestore document ID in the path. The update screen looks the item up in the ViewModel's list by that ID.

## 7. Dependency Creation

`WorkoutViewModel` needs three repositories in its constructor, which Android cannot supply by itself. `WorkoutRoutineFactory` implements `ViewModelProvider.Factory` to build it:

```
AppNavigation
  ├── WorkoutRoutineRepository()
  ├── ExerciseItemRepository()
  ├── FitnessGoalRepository()
  └── viewModel(factory = WorkoutRoutineFactory(...)) → WorkoutViewModel
```

This is manual dependency injection. A library such as Hilt could replace it in a larger project.

## 8. Key Design Decisions

| Decision | Reason |
|---|---|
| MVVM | Separates UI from logic and data. The ViewModel survives screen rotation. |
| Repository per entity | Keeps Firestore code in one place per feature and makes it easy to swap the data source. |
| Firestore snapshot listeners | Real-time updates with no polling or refresh button. |
| One shared ViewModel | Simple for a small app, and all screens see the same live data. |
| Jetpack Compose | Declarative UI that redraws automatically from state. |

## 9. Known Limitations and Trade-offs

- **Single ViewModel:** it handles all three features. Splitting it into one ViewModel per feature would scale better.
- **Listener lifecycle:** snapshot listeners are never removed. Store the `ListenerRegistration` and call `remove()` in `onCleared()`.
- **No authentication:** all users read and write the same data.
- **Callback-based repositories:** Kotlin `Flow` would be a cleaner way to expose live data.
- **No error state in the UI:** failures are only logged, so the user sees an empty list.
- **Free-text fields:** dates and priorities are not validated beyond being non-empty.

## 10. Possible Next Steps

1. Split `WorkoutViewModel` into feature-specific ViewModels.
2. Replace callbacks with `Flow` and `collectAsState()`.
3. Add Firebase Authentication and scope data per user.
4. Introduce Hilt for dependency injection.
5. Add unit tests for the ViewModel, using fake repositories.
