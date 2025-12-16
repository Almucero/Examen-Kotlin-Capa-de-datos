package com.turingalan.examen.di

import android.content.Context
import androidx.room.Room
import com.turingalan.examen.data.local.BookDao
import com.turingalan.examen.data.local.BookDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext applicationContext: Context
    ): BookDatabase {
        val database = Room.databaseBuilder(
            context = applicationContext,
            klass = BookDatabase::class.java,
            name = "book-db"
        ).fallbackToDestructiveMigration(false).build()
        return database
    }
    @Provides
    fun providesBookDao(
        database: BookDatabase
    ): BookDao {
        return database.getBookDao()
    }
}