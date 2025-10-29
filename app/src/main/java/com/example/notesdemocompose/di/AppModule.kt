package com.example.notesdemocompose.di

import android.app.Application
import androidx.room.Room
import com.example.notesdemocompose.data.data_sourch.NoteDatabase
import com.example.notesdemocompose.data.repository.NoteRepositoryImpl
import com.example.notesdemocompose.domain.repository.NoteRepository
import com.example.notesdemocompose.domain.use_case.AddNote
import com.example.notesdemocompose.domain.use_case.GetNoteList
import com.example.notesdemocompose.domain.use_case.NoteUseCases
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideNoteDatabase(appContext: Application): NoteDatabase {
        return Room.databaseBuilder(
            appContext,
            NoteDatabase::class.java,
            NoteDatabase.DATABASE_NAME
        ).build()
    }


    @Provides
    @Singleton
    fun provideNoteRepository(db: NoteDatabase): NoteRepository {
        return NoteRepositoryImpl(db.noteDao)
    }

    @Provides
    @Singleton
    fun provideNoteUseCases(repository: NoteRepository): NoteUseCases {
        return NoteUseCases(
            AddNote(repository),
            GetNoteList(repository)
        )
    }
}