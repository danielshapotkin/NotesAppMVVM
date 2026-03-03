package com.example.notesappmvvm.navigation.viewmodel

import com.example.notesappmvvm.data.database.Note
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Entity
import com.example.notesappmvvm.data.repository.NoteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch



class NoteViewModel(
    private val repository: NoteRepository
) : ViewModel() {
    val notes = repository.allNotes

    fun addNote(note: Note, onSucces: () -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insert(note)
            viewModelScope.launch(Dispatchers.Main) {
                onSucces()
            }
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repository.delete(note)
        }
    }
}