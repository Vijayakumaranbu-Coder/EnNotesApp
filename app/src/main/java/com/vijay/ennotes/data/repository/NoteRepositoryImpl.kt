package com.vijay.ennotes.data.repository

import com.vijay.ennotes.data.local.dao.NoteDao
import com.vijay.ennotes.data.mapper.toNote
import com.vijay.ennotes.data.mapper.toNoteEntity
import com.vijay.ennotes.data.mapper.toNotes
import com.vijay.ennotes.domain.model.Note
import com.vijay.ennotes.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NoteRepositoryImpl(
    private val noteDao: NoteDao
) : NoteRepository {
    override fun getNotes(): Flow<List<Note>> {
        return noteDao.getNotes().map { it.toNotes() }
    }

    override suspend fun getNoteById(id: Int): Note? {
        return noteDao.getNoteById(id)?.toNote()
    }

    override suspend fun insertNote(note: Note) {
        return noteDao.insertNote(note.toNoteEntity())
    }

    override suspend fun deleteNote(note: Note) {
        return noteDao.deleteNote(note.toNoteEntity())
    }

}