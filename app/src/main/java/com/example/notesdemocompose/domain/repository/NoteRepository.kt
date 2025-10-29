package com.example.notesdemocompose.domain.repository

import com.example.notesdemocompose.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface NoteRepository {

    suspend fun insertNote(note: Note)
    fun getNoteList(): Flow<List<Note>>
}