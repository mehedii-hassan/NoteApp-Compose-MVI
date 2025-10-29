package com.example.notesdemocompose.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesdemocompose.domain.model.Note
import com.example.notesdemocompose.domain.use_case.NoteUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class HomeViewmodel @Inject constructor(private val noteUseCases: NoteUseCases) : ViewModel() {

    private val _noteList = MutableStateFlow<List<Note>>(emptyList())
    val noteList: StateFlow<List<Note>> = _noteList


    fun onEvent(event: NotesEvent) {
        when (event) {
            NotesEvent.ShowNotes -> getNoteList()
            NotesEvent.RestoreNote -> TODO()
        }
    }

    private fun getNoteList() {
        viewModelScope.launch {
            noteUseCases.getNoteList().collect { noteList ->
                _noteList.value = noteList
            }

        }

    }
}