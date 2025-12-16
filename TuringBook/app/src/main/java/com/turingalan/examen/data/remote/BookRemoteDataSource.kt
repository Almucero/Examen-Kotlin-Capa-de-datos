package com.turingalan.examen.data.remote

import com.turingalan.examen.common.exception.BookNotFoundException
import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.remote.model.DocsInterno
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.shareIn
import javax.inject.Inject

class BookRemoteDataSource @Inject constructor(
    private val api: BookApi,
    private val scope: CoroutineScope
): BookDataSource {
    override suspend fun addAll(bookList: List<Book>) {
        TODO("NO SE IMPLEMENTA EN REMOTE")
    }

    override suspend fun readOne(id: String): Result<Book> {
        TODO("Not yet implemented")
//        val response = api.search(id)
//        return if (response.isSuccessful) {
//            val book = response.body()!!.toExternal()
//            Result.success(book)
//        } else {
//            Result.failure(RuntimeException())
//        }
    }
    /*
    *         val book = _fakeBooks.firstOrNull {book -> book.id == id}
        book?.let {
            return Result.success(book)
        }
        return Result.failure(exception=BookNotFoundException())*/

    override suspend fun observeByQuery(search: String): Flow<Result<List<Book>>> {
        TODO("Not yet implemented")
//        try {
//            val response = api.search(search)
//            val finalList = mutableListOf<Book>()
//            if (response.isSuccessful) {
//                val body = response.body()!!
//                for (result in body.results) {
//                    val remoteCharacter = result.toExternal()
//                    remoteCharacter.let {
//                        finalList.add(it)
//                    }
//                }
//                Result.success(finalList)
//            }
//            else {
//                val status = response.code()
//                Result.failure(RuntimeException("Error code: $status"))
//            }
//        } catch (ex: Exception) {
//            return Result.failure(ex)
//        }
    }

    override suspend fun isError() {
        TODO("Not yet implemented")
    }

    fun createQuery(search:String) = "title:$search"

    fun getWorkId(key:String) = key.removePrefix("/works/")
}

fun DocsInterno.toExternal(): Book {
    return Book(
        id = this.key,
        title = this.title,
        authors = this.author_name,
        publicationYear = this.first_publish_year
    )
}
