package com.example.noteapp.roomdb.db

import android.content.Context
import androidx.annotation.UiContext
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.noteapp.roomdb.DAO.NoteDao
import com.example.noteapp.roomdb.Note

@Database(entities = [Note::class], version = 1)
abstract class NoteDB: RoomDatabase() {
    abstract val notesDao: NoteDao

    companion object {

        @Volatile
        private var INSTANCE: NoteDB? = null

        fun getInstanceDB(context: Context): NoteDB {

            synchronized(this) {
                var instance = INSTANCE

                if(instance == null) {

                    instance = Room.databaseBuilder(
                        context = context.applicationContext,
                        NoteDB::class.java,
                        "notes_db"
                    ).build()
                }

                INSTANCE = instance

                return instance
            }
        }
    }

}