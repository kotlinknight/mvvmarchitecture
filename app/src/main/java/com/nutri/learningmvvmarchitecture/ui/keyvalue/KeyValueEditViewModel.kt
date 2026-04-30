package com.nutri.learningmvvmarchitecture.ui.keyvalue

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutri.learningmvvmarchitecture.data.model.KeyValue
import com.nutri.learningmvvmarchitecture.data.repository.KeyValueRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class KeyValueEditViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: KeyValueRepository
) : ViewModel() {

    sealed interface Event {
        data object Saved : Event
        data class ShowMessage(val message: String) : Event
    }

    private val existingKey: String? = savedStateHandle["key"]

    private val _uiState = MutableStateFlow(KeyValueEditUiState())
    val uiState: StateFlow<KeyValueEditUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<Event>()
    val events: SharedFlow<Event> = _events.asSharedFlow()

    init {
        val key = existingKey
        if (!key.isNullOrBlank()) {
            _uiState.update { it.copy(key = key, isExistingItem = true) }
            viewModelScope.launch {
                repository.observeByKey(key).collect { item ->
                    if (item != null) {
                        _uiState.update {
                            it.copy(
                                key = item.key,
                                value = item.value,
                                isExistingItem = true,
                                errorMessage = null
                            )
                        }
                    }
                }
            }
        }
    }

    fun onKeyChange(newKey: String) {
        if (_uiState.value.isExistingItem) return
        _uiState.update { it.copy(key = newKey, errorMessage = null) }
    }

    fun onValueChange(newValue: String) {
        _uiState.update { it.copy(value = newValue, errorMessage = null) }
    }

    fun save() {
        val key = _uiState.value.key.trim()
        val value = _uiState.value.value

        if (key.isBlank()) {
            viewModelScope.launch { _events.emit(Event.ShowMessage("Key cannot be empty")) }
            _uiState.update { it.copy(errorMessage = "Key cannot be empty") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            try {
                repository.upsert(KeyValue(key = key, value = value))
                _events.emit(Event.Saved)
            } catch (t: Throwable) {
                val message = t.message ?: "Failed to save"
                _uiState.update { it.copy(errorMessage = message) }
                _events.emit(Event.ShowMessage(message))
            } finally {
                _uiState.update { it.copy(isSaving = false) }
            }
        }
    }
}

