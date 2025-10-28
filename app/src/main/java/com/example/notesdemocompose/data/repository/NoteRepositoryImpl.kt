package com.example.notesdemocompose.data.repository

import com.example.notesdemocompose.data.data_sourch.NoteDao
import com.example.notesdemocompose.domain.model.Note
import com.example.notesdemocompose.domain.repository.NoteRepository

class NoteRepositoryImpl(private val dao: NoteDao) : NoteRepository {

    override suspend fun insertNote(note: Note) {
        dao.insertNote(note)
    }

}