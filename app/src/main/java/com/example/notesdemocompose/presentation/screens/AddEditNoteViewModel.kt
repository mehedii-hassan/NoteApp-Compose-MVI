package com.example.notesdemocompose.presentation.screens

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesdemocompose.domain.model.Note
import com.example.notesdemocompose.domain.use_case.NoteUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditNoteViewModel @Inject constructor(private val noteUseCases: NoteUseCases) : ViewModel() {

    private val _noteColor = mutableIntStateOf(Note.noteColors.random().toArgb())
    val noteColor: State<Int> = _noteColor

    fun onEvent(event: AddEditNoteEvent) {

        when (event) {
            is AddEditNoteEvent.ChangeColor -> _noteColor.intValue = event.color
            is AddEditNoteEvent.SaveNote -> saveNote()
        }
    }


    private fun saveNote() = viewModelScope.launch {
        try {
            noteUseCases.addNote(
                Note(
                    title = noteTitle.value.text,
                    content = noteContent.value.text,
                    timestamp = System.currentTimeMillis(),
                    color = noteColor.value,
                    id = currentNoteId
                )
            )
            _eventFlow.emit(UiEvent.SaveNote)
        } catch (e: InvalidNoteException) {
            _eventFlow.emit(
                UiEvent.ShowSnackbar(
                    message = e.message ?: "Couldn't save note"
                )
            )
        }

    }
}

