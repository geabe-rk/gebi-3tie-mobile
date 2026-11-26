package com.example.gebi_3tie_mobile.Home.Data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.gebi_3tie_mobile.Home.Data.entity.NoteEntity

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes")
    suspend fun getAll(): List<NoteEntity>

    @Insert
    suspend fun insert(note: NoteEntity)
}