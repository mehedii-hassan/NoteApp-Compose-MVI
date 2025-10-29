package com.example.notesdemocompose.presentation.screens


sealed class NotesEvent {
    object  ShowNotes : NotesEvent()
    object RestoreNote: NotesEvent()
    //object ToggleOrderSection: NotesEvent()
}
