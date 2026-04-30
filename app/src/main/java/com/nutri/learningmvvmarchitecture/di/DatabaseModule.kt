package com.nutri.learningmvvmarchitecture.di

import android.content.Context
import androidx.room.Room
import com.nutri.learningmvvmarchitecture.data.local.AppDatabase
import com.nutri.learningmvvmarchitecture.data.local.KeyValueDao
import com.nutri.learningmvvmarchitecture.data.repository.KeyValueRepository
import com.nutri.learningmvvmarchitecture.data.repository.KeyValueRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private const val DB_NAME = "learning_mvvm.db"

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(context, AppDatabase::class.java, DB_NAME)
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideKeyValueDao(db: AppDatabase): KeyValueDao = db.keyValueDao()

    @Provides
    @Singleton
    fun provideKeyValueRepository(dao: KeyValueDao): KeyValueRepository {
        return KeyValueRepositoryImpl(dao)
    }
}

