package com.example.notesdemocompose.data.data_sourch

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.notesdemocompose.domain.model.Note

@Database(entities = [Note::class], version = 2, exportSchema = true)
abstract class NoteDatabase : RoomDatabase() {
    abstract val noteDao: NoteDao

    companion object {
        const val DATABASE_NAME = "notes_db"
    }
}