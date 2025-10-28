package com.example.notesdemocompose.presentation.screens

sealed class AddEditNoteEvent {
    data class ChangeColor(val color: Int) : AddEditNoteEvent()
    object SaveNote: AddEditNoteEvent()
}