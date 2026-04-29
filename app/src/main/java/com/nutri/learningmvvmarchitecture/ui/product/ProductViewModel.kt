package com.nutri.learningmvvmarchitecture.ui.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutri.learningmvvmarchitecture.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ProductListUiState>(ProductListUiState.Loading)
    val uiState: StateFlow<ProductListUiState> = _uiState.asStateFlow()

    init {
        getProducts()
    }

    fun getProducts() {
        viewModelScope.launch {
            _uiState.value = ProductListUiState.Loading
            repository.getProducts()
                .onSuccess { products ->
                    _uiState.value = ProductListUiState.Success(products)
                }
                .onFailure { exception ->
                    _uiState.value = ProductListUiState.Error(exception.message ?: "Unknown error occurred")
                }
        }
    }
}