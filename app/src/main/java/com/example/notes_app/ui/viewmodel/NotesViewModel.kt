package com.example.notes_app.ui.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.notes_app.data.Note
import com.example.notes_app.data.NoteDatabase
import com.example.notes_app.data.repository.NoteRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class SortType { DATE, TITLE }

fun sortNotes(notes: List<Note>, sortType: SortType): List<Note> {
    return when (sortType) {
        SortType.DATE -> notes.sortedByDescending { it.updatedAt }
        SortType.TITLE -> notes.sortedBy { it.title.lowercase() }
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class NotesViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = NoteRepository(NoteDatabase.getDatabase(application).noteDao())

    val searchQuery = MutableStateFlow("")
    val sortType = MutableStateFlow(SortType.DATE)

    val notes: StateFlow<List<Note>> = searchQuery
        .flatMapLatest { repository.getNotes(it.trim()) }
        .combine(sortType) { list, sort -> sortNotes(list, sort) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    var title by mutableStateOf("")
    var content by mutableStateOf("")
    var isNewNote by mutableStateOf(true)
        private set
    var editedAt by mutableStateOf(0L)
        private set

    private var currentNote: Note? = null
    private var loadedId: Int? = null

    fun loadNote(id: Int) {
        if (loadedId == id) return
        loadedId = id
        currentNote = null
        title = ""
        content = ""
        isNewNote = id == -1
        editedAt = System.currentTimeMillis()
        if (id == -1) return

        viewModelScope.launch {
            val note = repository.getNote(id)
            if (note != null) {
                currentNote = note
                title = note.title
                content = note.content
                editedAt = note.updatedAt
            }
        }
    }

    fun saveNote(): String? {
        if (loadedId == null) return null
        loadedId = null

        if (title.isBlank() && content.isBlank()) {
            return if (currentNote == null) "Empty note discarded" else null
        }

        val finalTitle = title.trim().ifEmpty { "Untitled" }
        val now = System.currentTimeMillis()
        val note = currentNote

        if (note == null) {
            viewModelScope.launch {
                repository.insert(Note(title = finalTitle, content = content, createdAt = now, updatedAt = now))
            }
            return "Note saved"
        }

        if (note.title == finalTitle && note.content == content) return null

        viewModelScope.launch {
            repository.update(note.copy(title = finalTitle, content = content, updatedAt = now))
        }
        return "Note saved"
    }

    fun deleteCurrentNote() {
        val note = currentNote ?: return
        loadedId = null
        viewModelScope.launch { repository.delete(note) }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch { repository.delete(note) }
    }
}
