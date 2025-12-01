App Description

This Note App is designed to be fast, minimal, and user-friendly.
It uses modern Android development practices and follows the latest Jetpack guidelines.

Features:
flow :
Open App -> Click FAB Button (open a add note Dialog) -> Add Note (save note) -> (Display Saved Notes) -> Click Note Item (Open Delete Dialog) -> if you want delete ->Delete the Note ,
-> if you want  update note -> double click Note list Item (open update Dialog) -> Update.

1.Create notes with title and description & Auto-save current date & time
2.List notes in a clean Compose UI
3.Custom color picker for note backgrounds
4.Floating Action Button to add new notes
5.Room Database for local storage
6.MVVM + Repository pattern


Architecture Explanation (MVVM + Repository + Room)
The app follows MVVM (Model – View – ViewModel) using the Repository pattern for clean separation of concerns.

1️.Model Layer

Represents the data structure and database.
Note.kt
Contains the note data (title, content, date, color, id).
Room Database (NotesDB.kt)
Handles local storage using SQLite behind the scenes.
NoteDAO.kt
Contains SQL queries
Insert, delete, update, fetch all notes

2️.Repository Layer

NoteRepository.kt
Acts as a bridge between ViewModel and Room Database
Performs database operations on background threads
Ensures UI is not blocked during DB operations

3️.ViewModel Layer
NoteViewModel.kt
Holds app data in a lifecycle-aware way
Calls repository functions
Exposes notes list as LiveData or StateFlow
Survives configuration changes (screen rotation)
NoteViewModelFactory.kt
Used to pass the repository instance into the ViewModel

4️. UI Layer (Jetpack Compose)

Contains all screens and composables.
Example Files:
DisplayNoteList.kt → Shows list of notes
DisplayDialog.kt → Add note popup dialog
NoteListItem.kt → Individual note UI
MyColorPicker.kt → Optional color picker
NoteyAppActivity.kt → Main activity that sets Compose content
Compose automatically observes note changes and updates the UI.
