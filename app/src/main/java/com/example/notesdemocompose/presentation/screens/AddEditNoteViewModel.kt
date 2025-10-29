package com.example.notesdemocompose.presentation.screens

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesdemocompose.domain.model.InvalidNoteException
import com.example.notesdemocompose.domain.model.Note
import com.example.notesdemocompose.domain.use_case.NoteUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditNoteViewModel @Inject constructor(private val noteUseCases: NoteUseCases) : ViewModel() {

    private val _noteColor = mutableIntStateOf(Note.noteColors.random().toArgb())
    val noteColor: State<Int> = _noteColor

    private val _noteTitle = mutableStateOf("")
    val noteTitle = _noteTitle
    private val _noteDesc = mutableStateOf("")
    val noteDesc = _noteDesc

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    fun onEvent(event: AddEditNoteEvent) {

        when (event) {
            is AddEditNoteEvent.EnteredTitle -> _noteTitle.value = event.value
            is AddEditNoteEvent.EnteredDesc -> _noteDesc.value = event.value
            is AddEditNoteEvent.ChangeColor -> _noteColor.intValue = event.color
            is AddEditNoteEvent.SaveNote -> saveNote()
        }
    }


    private fun saveNote() = viewModelScope.launch {
        try {
            noteUseCases.addNote(
                Note(
                    title = noteTitle.value,
                    content = noteDesc.value,
                    timestamp = System.currentTimeMillis(),
                    color = noteColor.value
                )
            )
            _eventFlow.emit(UiEvent.SaveNote)
        } catch (e: InvalidNoteException) {
            _eventFlow.emit(
                UiEvent.ShowSnackBar(
                    message = e.message ?: "Couldn't save note"
                )
            )
        }

    }

    sealed class UiEvent {
        data class ShowSnackBar(val message: String) : UiEvent()
        object SaveNote : UiEvent()
    }
}

