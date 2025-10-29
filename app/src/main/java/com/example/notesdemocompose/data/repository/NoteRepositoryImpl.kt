package com.example.notesdemocompose.data.repository

import com.example.notesdemocompose.data.data_sourch.NoteDao
import com.example.notesdemocompose.domain.model.Note
import com.example.notesdemocompose.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

class NoteRepositoryImpl(private val dao: NoteDao) : NoteRepository {

    override suspend fun insertNote(note: Note) {
        dao.insertNote(note)
    }

    override fun getNoteList(): Flow<List<Note>> {
        return dao.getNoteList()
    }

}