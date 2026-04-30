package com.nutri.learningmvvmarchitecture.data.repository

import com.nutri.learningmvvmarchitecture.data.model.KeyValue
import kotlinx.coroutines.flow.Flow

interface KeyValueRepository {
    fun observeAll(): Flow<List<KeyValue>>
    fun observeByKey(key: String): Flow<KeyValue?>

    suspend fun upsert(item: KeyValue)
    suspend fun deleteByKey(key: String)
}

