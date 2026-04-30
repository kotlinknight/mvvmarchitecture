package com.nutri.learningmvvmarchitecture.ui.keyvalue

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutri.learningmvvmarchitecture.data.model.KeyValue
import com.nutri.learningmvvmarchitecture.data.repository.KeyValueRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class KeyValueListViewModel @Inject constructor(
    private val repository: KeyValueRepository
) : ViewModel() {

    val items: StateFlow<List<KeyValue>> = repository.observeAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun deleteByKey(key: String) {
        viewModelScope.launch {
            repository.deleteByKey(key)
        }
    }
}

