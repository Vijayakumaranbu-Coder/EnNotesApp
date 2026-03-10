package com.vijay.ennotes.domain.usecase

import com.vijay.ennotes.domain.model.Note
import com.vijay.ennotes.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

class GetNotesUseCase(
    private val repository: NoteRepository
) {
    operator fun invoke(): Flow<List<Note>> {
        return repository.getNotes()
    }
}