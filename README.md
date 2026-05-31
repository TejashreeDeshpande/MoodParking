# MoodParking

An Android application built with Jetpack Compose that allows users to "park" their moods.

## Architecture: MVI (Model-View-Intent)

This project follows the **MVI (Model-View-Intent)** architectural pattern to ensure a predictable state management and a clear separation of concerns.

### Core Components

1.  **Model (State)**:
    *   Defined in `MoodState.kt`.
    *   Represents the single source of truth for the UI.
    *   The UI observes this state and reacts to any changes.
    *   *Example:* `val isLoading: Boolean`, `val selectedMood: Mood?`.

2.  **Intent**:
    *   Defined in `MoodIntent.kt`.
    *   Represents user actions or system events that intend to change the state.
    *   *Example:* `SelectMood(mood)`, `SaveMood`, `UpdateNote(text)`.

3.  **View**:
    *   Implemented using Jetpack Compose.
    *   Observes the `StateFlow` from the ViewModel.
    *   Dispatches `Intents` back to the ViewModel based on user interactions.

4.  **Effect (Side Effects)**:
    *   Defined in `MoodEffect.kt`.
    *   Used for one-time events that shouldn't be part of the persistent state, such as showing a Snackbar, navigating, or displaying a Toast.
    *   *Example:* `ShowMessage(message)`.

5.  **ViewModel**:
    *   The `MoodViewModel.kt` acts as the orchestrator.
    *   It exposes a `state` (StateFlow) and an `effect` (Flow).
    *   The `onIntent(intent: MoodIntent)` function is the single entry point for all user actions, where it processes the intent and updates the state accordingly.

### Data Flow

1.  **User** interacts with the **View** (e.g., clicks a mood).
2.  **View** sends an **Intent** to the **ViewModel**.
3.  **ViewModel** processes the intent (e.g., updates data, performs a network call).
4.  **ViewModel** updates the **State**.
5.  **View** observes the new **State** and re-renders itself.
6.  If a side effect is needed, the **ViewModel** sends an **Effect**, which the **View** handles (e.g., shows a message).

---
*Built with ❤️ using Jetpack Compose and MVI.*
