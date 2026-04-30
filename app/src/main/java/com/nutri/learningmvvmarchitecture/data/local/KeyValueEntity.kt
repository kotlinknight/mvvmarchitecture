package com.nutri.learningmvvmarchitecture.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.nutri.learningmvvmarchitecture.data.model.KeyValue

@Entity(tableName = "key_values")
data class KeyValueEntity(
	@PrimaryKey
	val key: String,
	val value: String
)

fun KeyValueEntity.toDomain(): KeyValue = KeyValue(
	key = key,
	value = value
)

fun KeyValue.toEntity(): KeyValueEntity = KeyValueEntity(
	key = key,
	value = value
)

