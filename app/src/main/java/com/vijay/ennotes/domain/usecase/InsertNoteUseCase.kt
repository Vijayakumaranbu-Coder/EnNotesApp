package com.vijay.ennotes.domain.usecase

import com.vijay.ennotes.domain.model.Note
import com.vijay.ennotes.domain.repository.NoteRepository

class InsertNoteUseCase(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(note: Note) {
        return repository.insertNote(note)
    }
}