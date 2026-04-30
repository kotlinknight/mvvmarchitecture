package com.nutri.learningmvvmarchitecture.data.local
import androidx.room.Database
import androidx.room.RoomDatabase
@Database(entities = [KeyValueEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun keyValueDao(): KeyValueDao
}
