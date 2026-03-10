package com.vijay.ennotes.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vijay.ennotes.domain.model.Note
import com.vijay.ennotes.domain.usecase.DeleteNoteUseCase
import com.vijay.ennotes.domain.usecase.GetNoteByIdUseCase
import com.vijay.ennotes.domain.usecase.GetNotesUseCase
import com.vijay.ennotes.domain.usecase.InsertNoteUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class NoteViewModel(
    private val getNotesUseCase: GetNotesUseCase,
    private val getNoteByIdUseCase: GetNoteByIdUseCase,
    private val insertNoteUseCase: InsertNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase,
): ViewModel() {

    private val _state = MutableStateFlow<NoteUiState>(NoteUiState.Loading)
    val state = _state.asStateFlow()

    private val _note = MutableSharedFlow<Note>()
    val note = _note.asSharedFlow()

    init {
        getNotes()
    }

    private fun getNotes() {
        viewModelScope.launch {
            getNotesUseCase()
                .catch {
                    _state.value = NoteUiState.Error(it.message ?: "Unknown error")
                }
                .collect {
                    _state.value = NoteUiState.Success(it)
                }
        }
    }

    fun getNoteById(id: Int) {
        viewModelScope.launch {
            getNoteByIdUseCase(id)?.let {
                _note.emit(it)
            }
        }
    }

    fun insertNote(note: Note) {
        viewModelScope.launch {
            insertNoteUseCase(note)
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            deleteNoteUseCase(note)
        }
    }
}