package com.turingalan.examen.data

import com.turingalan.examen.data.model.Book
import kotlinx.coroutines.flow.Flow


// TODO Completar con los métodos necesarios
interface BookDataSource {
    suspend fun readOne(id:String):Result<Book>
    suspend fun observeByQuery(search:String):Flow<Result<List<Book>>>
    suspend fun isError()

    suspend fun addAll(bookList: List<Book>)
}