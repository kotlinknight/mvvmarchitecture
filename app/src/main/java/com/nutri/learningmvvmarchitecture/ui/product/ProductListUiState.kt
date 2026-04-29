package com.nutri.learningmvvmarchitecture.ui.product

import com.nutri.learningmvvmarchitecture.data.model.Product

sealed interface ProductListUiState {
    object Loading : ProductListUiState
    data class Success(val products: List<Product>) : ProductListUiState
    data class Error(val message: String) : ProductListUiState
}