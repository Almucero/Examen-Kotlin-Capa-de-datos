package com.turingalan.examen.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.turingalan.examen.data.model.Book

@Entity("book")
data class BookEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val publicationYear: Int,
    //val authors: String
)

fun Book.toEntity(): BookEntity {
    return BookEntity(
        id = this.id,
        title = this.title,
        publicationYear = this.publicationYear,
        //authors = this.authors
    )
}

fun List<Book>.toEntity():List<BookEntity> = this.map(Book::toEntity)

fun BookEntity.toModel(): Book {
    return Book(
        id = this.id,
        title = this.title,
        publicationYear = this.publicationYear,
        //authors = this.authors
    )
}

fun List<BookEntity>.toModel(): List<Book> {
    return this.map(BookEntity::toModel)
}