package com.vijay.ennotes.presentation

import com.vijay.ennotes.domain.model.Note

sealed interface NoteUiState {
    data object Loading: NoteUiState
    data class Success(val notes: List<Note>): NoteUiState
    data class Error(val message: String): NoteUiState
}