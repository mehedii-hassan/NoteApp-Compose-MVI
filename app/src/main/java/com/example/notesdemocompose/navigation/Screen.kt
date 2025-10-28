package com.example.notesdemocompose.navigation

sealed class Screen(val route: String) {
    object NotesScreen : Screen("home_screen")
    object AddEditNoteScreen : Screen("add_edit_note_screen")
}