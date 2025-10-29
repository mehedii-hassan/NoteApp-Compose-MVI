package com.example.notesdemocompose.domain.use_case

import com.example.notesdemocompose.domain.model.Note
import com.example.notesdemocompose.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

class GetNoteList(private val repository: NoteRepository) {


    operator fun invoke(): Flow<List<Note>> {
        return repository.getNoteList()
    }
}