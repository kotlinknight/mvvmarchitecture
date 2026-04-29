package com.nutri.learningmvvmarchitecture.ui.product

import com.nutri.learningmvvmarchitecture.data.model.Product

sealed interface ProductDetailUiState {
    object Loading : ProductDetailUiState
    data class Success(val product: Product) : ProductDetailUiState
    data class Error(val message: String) : ProductDetailUiState
}