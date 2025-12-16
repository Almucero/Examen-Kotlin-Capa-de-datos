package com.turingalan.examen.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(book: BookEntity): Long
    @Query("SELECT * FROM book")
    suspend fun getAll(): List<BookEntity>
    @Query("SELECT * FROM book WHERE id= :q")
    fun observeByQuery(q: String): Flow<List<BookEntity>>
    @Query("SELECT * FROM book WHERE id= :id")
    suspend fun readCharacterById(id: String): BookEntity?
}