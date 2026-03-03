package com.example.notesappmvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesappmvvm.data.database.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch



class MainViewModel : ViewModel() {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    fun addNote(title: String, subtitle: String) {
        viewModelScope.launch {
            val currentList = _notes.value.toMutableList()
            val newNote = Note(
                title = title,
                subtitle = subtitle
            )
            currentList.add(newNote)
            _notes.value = currentList
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            _notes.value = _notes.value - note
        }
    }
}