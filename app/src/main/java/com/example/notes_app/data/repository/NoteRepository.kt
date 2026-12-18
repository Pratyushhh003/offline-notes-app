package com.example.notes_app.data.repository

import com.example.notes_app.data.Note
import com.example.notes_app.data.NoteDao

class NoteRepository(private val dao: NoteDao) {

    fun getNotes(query: String) = dao.getNotes(query)

    suspend fun getNote(id: Int) = dao.getNote(id)

    suspend fun insert(note: Note) = dao.insert(note)

    suspend fun update(note: Note) = dao.update(note)

    suspend fun delete(note: Note) = dao.delete(note)
}
