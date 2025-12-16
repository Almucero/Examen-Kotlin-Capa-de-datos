package com.turingalan.examen.data.repository

import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.di.LocalDataSource
import com.turingalan.examen.di.RemoteDataSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.addAll

class BookRepositoryImpl @Inject constructor(
    @RemoteDataSource private val remoteDataSource: BookDataSource,
    @LocalDataSource private val localDataSource: BookDataSource,
    private val scope: CoroutineScope
): BookRepository {
    override suspend fun readOne(id: String): Result<Book> {
        return localDataSource.readOne(id)
    }

    override suspend fun observeByQuery(search: String): Flow<Result<List<Book>>> {
        return remoteDataSource.observeByQuery(createQuery(search))
    }

    override suspend fun addAll(bookList: List<Book>) {
        localDataSource.addAll(bookList)
    }

    fun createQuery(search:String) = "title:$search"

    fun getWorkId(key:String) = key.removePrefix("/works/")
}