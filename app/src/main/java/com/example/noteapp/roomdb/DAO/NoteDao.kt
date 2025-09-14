package com.example.noteapp.roomdb.DAO

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.noteapp.roomdb.Note
import kotlinx.coroutines.flow.Flow

//@Dao
//interface NoteDao {
//
//    @Insert
//    suspend fun insert(note: Note)
//
//    @Query("SELECT * FROM notes_table")
//    fun getAllNotes(): LiveData<List<Note>>
//}

@Dao
interface NoteDao {

    @Insert
    suspend fun insert(note: Note)

    @Query("SELECT * FROM notes_table")
    fun getAllNotes(): Flow<List<Note>>
}