package com.example.notes_app

import com.example.notes_app.data.Note
import com.example.notes_app.ui.viewmodel.SortType
import com.example.notes_app.ui.viewmodel.sortNotes
import org.junit.Assert.assertEquals
import org.junit.Test

class SortNotesTest {

    private val notes = listOf(
        Note(id = 1, title = "banana", content = "", createdAt = 0, updatedAt = 100),
        Note(id = 2, title = "Apple", content = "", createdAt = 0, updatedAt = 300),
        Note(id = 3, title = "cherry", content = "", createdAt = 0, updatedAt = 200)
    )

    @Test
    fun sortByTitle() {
        val result = sortNotes(notes, SortType.TITLE).map { it.title }
        assertEquals(listOf("Apple", "banana", "cherry"), result)
    }

    @Test
    fun sortByDate() {
        val result = sortNotes(notes, SortType.DATE).map { it.id }
        assertEquals(listOf(2, 3, 1), result)
    }
}
