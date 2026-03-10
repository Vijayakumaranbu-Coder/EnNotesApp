package com.vijay.ennotes.data.mapper

import com.vijay.ennotes.data.local.entity.NoteEntity
import com.vijay.ennotes.domain.model.Note

fun NoteEntity.toNote(): Note {
    return Note(
        id = id,
        title = title,
        content = content,
        date = date
    )
}

fun List<NoteEntity>.toNotes(): List<Note> {
    return this.map { it.toNote() }
}

fun Note.toNoteEntity(): NoteEntity {
    return NoteEntity(
        id = id,
        title = title,
        content = content,
        date = date
    )
}

