package com.turingalan.examen.data.local

import com.turingalan.examen.common.exception.BookNotFoundException
import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class BookLocalDataSource @Inject constructor(
    private val bookDao: BookDao
): BookDataSource {
    override suspend fun addAll(bookList: List<Book>) {
        bookList.forEach { book ->
            val entity = book.toEntity()
            withContext(Dispatchers.IO) {
                bookDao.insert(entity)
            }
        }
    }

    override suspend fun readOne(id: String): Result<Book> {
        val entity = bookDao.readCharacterById(id)
        return if (entity==null)
            Result.failure(BookNotFoundException())
        else
            Result.success(entity.toModel())
    }

    override suspend fun observeByQuery(search: String): Flow<Result<List<Book>>> {
        val databaseFlow = bookDao.observeByQuery(search)
        return databaseFlow.map { entities ->
            Result.success(entities.toModel())
        }
    }

    override suspend fun isError() {
        TODO("Not yet implemented")
    }
}