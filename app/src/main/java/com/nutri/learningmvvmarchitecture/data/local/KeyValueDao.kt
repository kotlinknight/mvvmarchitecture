package com.nutri.learningmvvmarchitecture.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface KeyValueDao {

    @Query("SELECT * FROM key_values ORDER BY `key` ASC")
    fun observeAll(): Flow<List<KeyValueEntity>>

    @Query("SELECT * FROM key_values WHERE `key` = :key LIMIT 1")
    fun observeByKey(key: String): Flow<KeyValueEntity?>

    @Upsert
    suspend fun upsert(entity: KeyValueEntity)

    @Query("DELETE FROM key_values WHERE `key` = :key")
    suspend fun deleteByKey(key: String)
}

