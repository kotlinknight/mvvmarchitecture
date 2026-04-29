package com.nutri.learningmvvmarchitecture.ui.navigation

sealed class Screen(val route: String) {
    object ProductList : Screen("product_list")
    object ProductDetails : Screen("product_details/{productId}") {
        fun createRoute(productId: Int) = "product_details/$productId"
    }
}