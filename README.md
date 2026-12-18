# Notes App (Offline-First)

A simple notes app for Android, styled like iPhone Notes. Everything is stored locally with Room, so it works fully offline.

## Features
- Create, edit and delete notes
- Notes auto-save when you go back or tap Done
- Search by title or content
- Sort by date edited or title
- Long-press a note in the list to delete it
- Light and dark mode

## Tech Stack
- Kotlin
- Jetpack Compose (Material 3)
- MVVM (ViewModel + Repository)
- Room database
- Coroutines and Flow
- Navigation Compose

## Project Structure
```
com.example.notes_app
├── data
│   ├── Note.kt
│   ├── NoteDao.kt
│   ├── NoteDatabase.kt
│   └── repository/NoteRepository.kt
├── ui
│   ├── screens/NotesListScreen.kt
│   ├── screens/NoteEditorScreen.kt
│   ├── screens/DateFormat.kt
│   ├── viewmodel/NotesViewModel.kt
│   └── theme
└── MainActivity.kt
```

## How It Works
The UI reads notes from `NotesViewModel`, which gets them from `NoteRepository`. The repository talks to Room through `NoteDao`. The DAO returns a `Flow`, so the list updates on its own whenever a note is added, edited or deleted.

## How to Run
1. Open the project in Android Studio.
2. Let Gradle sync.
3. Run on an emulator or a phone (Android 7.0+).

## Screenshots

| Notes list | Editor | Search |
|---|---|---|
| <img src="screenshots/list.png" width="220"> | <img src="screenshots/editor.png" width="220"> | <img src="screenshots/search.png" width="220"> |

| Delete | Dark mode |
|---|---|
| <img src="screenshots/delete.png" width="220"> | <img src="screenshots/dark.png" width="220"> |
