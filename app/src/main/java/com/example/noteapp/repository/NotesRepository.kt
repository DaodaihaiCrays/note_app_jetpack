package com.example.noteapp.repository

import androidx.lifecycle.LiveData
import com.example.noteapp.roomdb.DAO.NoteDao
import com.example.noteapp.roomdb.Note
import kotlinx.coroutines.flow.Flow

//class NotesRepository(private var noteDao: NoteDao) {
//    val allNotes: LiveData<List<Note>> = noteDao.getAllNotes()
//
//    suspend fun insertNote(note: Note) {
//       noteDao.insert(note)
//    }
//}

class NotesRepository(private var noteDao: NoteDao) {
    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()

    // Tam dung coroutin o main thread Ui va khong block thread nay, chi block coroutin trong thread main ui
    suspend fun insertNote(note: Note) {
        noteDao.insert(note)
    }
}