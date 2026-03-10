package com.vijay.ennotes.domain.usecase

import com.vijay.ennotes.domain.model.Note
import com.vijay.ennotes.domain.repository.NoteRepository

class DeleteNoteUseCase(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(note: Note) {
        return repository.deleteNote(note)
    }
}