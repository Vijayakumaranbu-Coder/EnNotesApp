package com.vijay.ennotes.domain.usecase

import com.vijay.ennotes.domain.model.Note
import com.vijay.ennotes.domain.repository.NoteRepository

class GetNoteByIdUseCase(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(id: Int): Note? {
        return repository.getNoteById(id)
    }
}