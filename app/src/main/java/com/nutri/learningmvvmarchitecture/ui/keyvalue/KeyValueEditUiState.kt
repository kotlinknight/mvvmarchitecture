package com.nutri.learningmvvmarchitecture.ui.keyvalue

data class KeyValueEditUiState(
    val key: String = "",
    val value: String = "",
    val isExistingItem: Boolean = false,
    val isSaving: Boolean = false,
    val errorMessage: String? = null
)

