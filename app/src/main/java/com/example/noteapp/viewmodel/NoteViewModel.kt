package com.example.noteapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteapp.repository.NoteRepository
import com.example.noteapp.roomdb.Note
import kotlinx.coroutines.launch

class NoteViewModel(private val repository: NoteRepository): ViewModel() {
    val allNotes: LiveData<List<Note>> = repository.allNotes
    fun insert(note: Note){
        viewModelScope.launch {
            repository.insertNote(note)
        }
    }

    fun update(note: Note){
        viewModelScope.launch {
            repository.updateNote(note)
        }
    }

    fun delete(note: Note){
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }
}