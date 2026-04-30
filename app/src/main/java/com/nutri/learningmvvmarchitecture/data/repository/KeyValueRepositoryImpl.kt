package com.nutri.learningmvvmarchitecture.data.repository

import com.nutri.learningmvvmarchitecture.data.local.KeyValueDao
import com.nutri.learningmvvmarchitecture.data.local.toDomain
import com.nutri.learningmvvmarchitecture.data.local.toEntity
import com.nutri.learningmvvmarchitecture.data.model.KeyValue
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class KeyValueRepositoryImpl @Inject constructor(
    private val dao: KeyValueDao
) : KeyValueRepository {

    override fun observeAll(): Flow<List<KeyValue>> {
        return dao.observeAll().map { list -> list.map { it.toDomain() } }
    }

    override fun observeByKey(key: String): Flow<KeyValue?> {
        return dao.observeByKey(key).map { it?.toDomain() }
    }

    override suspend fun upsert(item: KeyValue) {
        dao.upsert(item.toEntity())
    }

    override suspend fun deleteByKey(key: String) {
        dao.deleteByKey(key)
    }
}

