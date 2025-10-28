package com.example.notesdemocompose.domain.repository

import com.example.notesdemocompose.domain.model.Note

interface NoteRepository {

    suspend fun insertNote(note: Note)
}