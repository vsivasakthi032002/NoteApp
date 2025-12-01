package com.example.noteapp.repository

import androidx.lifecycle.LiveData
import com.example.noteapp.roomdb.Note
import com.example.noteapp.roomdb.NoteDAO

class NoteRepository(private val noteDAO: NoteDAO) {

    val allNotes: LiveData<List<Note>> = noteDAO.getAllNotes()

    suspend fun insertNote(note: Note){
        return noteDAO.insert(note)
    }

    suspend fun updateNote(note: Note){
        return noteDAO.update(note)
    }

    suspend fun deleteNote(note: Note){
        return noteDAO.delete(note)
    }
}