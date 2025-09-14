package com.example.noteapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteapp.repository.NotesRepository
import com.example.noteapp.roomdb.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

//class NoteViewModel(private val noteRepository: NotesRepository): ViewModel() {
//    val allNotes: LiveData<List<Note>> = noteRepository.allNotes
//
//    fun insertNote(note: Note) = viewModelScope.launch {
//        noteRepository.insertNote(note)
//    }
//}

class NoteViewModel(private val noteRepository: NotesRepository): ViewModel() {
    val allNotes: Flow<List<Note>> = noteRepository.allNotes

    //Tao coroutin o main thread ui
    fun insertNote(note: Note) = viewModelScope.launch {
        noteRepository.insertNote(note)
    }
}