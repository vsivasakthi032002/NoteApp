package com.example.noteapp.roomdb

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Note::class], version = 2)
abstract class NotesDB : RoomDatabase() {
    abstract val noteDAO: NoteDAO

    companion object {
        @Volatile
        private var INSTANCE: NotesDB? = null
        fun getInstance(context: Context): NotesDB {
            synchronized(this) {
                var instance = INSTANCE
                if (instance == null) {
                    instance = Room.databaseBuilder(
                        context = context.applicationContext,
                        NotesDB::class.java,
                        "notes_db"
                    ).build()
                }
                INSTANCE = instance
                return instance
            }
        }
    }

}