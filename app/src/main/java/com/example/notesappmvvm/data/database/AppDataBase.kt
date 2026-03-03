package com.example.notesappmvvm.data.database
import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.notesappmvvm.data.database.Note
import com.example.notesappmvvm.data.database.NoteDao

@Database(
    entities = [Note::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun noteDao(): NoteDao
}