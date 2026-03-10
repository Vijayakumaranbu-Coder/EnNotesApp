package com.vijay.ennotes.di

import android.content.Context
import com.vijay.ennotes.data.local.NoteDatabase
import com.vijay.ennotes.data.repository.NoteRepositoryImpl
import com.vijay.ennotes.domain.usecase.DeleteNoteUseCase
import com.vijay.ennotes.domain.usecase.GetNoteByIdUseCase
import com.vijay.ennotes.domain.usecase.GetNotesUseCase
import com.vijay.ennotes.domain.usecase.InsertNoteUseCase

class NoteModule(context: Context) {

    private val noteDatabase: NoteDatabase by lazy {
        NoteDatabase.getInstance(context)
    }

    private val noteDao = noteDatabase.noteDao

    private val noteRepository: NoteRepositoryImpl by lazy {
        NoteRepositoryImpl(noteDao)
    }

    val getNotesUseCase: GetNotesUseCase by lazy {
        GetNotesUseCase(noteRepository)
    }

    val getNoteByIdUseCase: GetNoteByIdUseCase by lazy {
        GetNoteByIdUseCase(noteRepository)
    }

    val insertNoteUseCase: InsertNoteUseCase by lazy {
        InsertNoteUseCase(noteRepository)
    }

    val deleteNoteUseCase: DeleteNoteUseCase by lazy {
        DeleteNoteUseCase(noteRepository)
    }

}