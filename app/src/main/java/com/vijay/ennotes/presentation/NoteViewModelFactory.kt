package com.vijay.ennotes.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.vijay.ennotes.domain.usecase.DeleteNoteUseCase
import com.vijay.ennotes.domain.usecase.GetNoteByIdUseCase
import com.vijay.ennotes.domain.usecase.GetNotesUseCase
import com.vijay.ennotes.domain.usecase.InsertNoteUseCase

class NoteViewModelFactory(
    private val getNotesUseCase: GetNotesUseCase,
    private val getNoteByIdUseCase: GetNoteByIdUseCase,
    private val insertNoteUseCase: InsertNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase
): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(NoteViewModel::class.java)) {
            NoteViewModel(
                getNotesUseCase = getNotesUseCase,
                getNoteByIdUseCase = getNoteByIdUseCase,
                insertNoteUseCase = insertNoteUseCase,
                deleteNoteUseCase = deleteNoteUseCase
            ) as T
        } else throw IllegalArgumentException("Unknown ViewModel class")
    }
}