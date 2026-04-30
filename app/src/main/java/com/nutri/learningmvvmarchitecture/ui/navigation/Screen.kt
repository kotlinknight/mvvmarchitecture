package com.nutri.learningmvvmarchitecture.ui.navigation

import android.net.Uri

sealed class Screen(val route: String) {
    object ProductList : Screen("product_list")
    object ProductDetails : Screen("product_details/{productId}") {
        fun createRoute(productId: Int) = "product_details/$productId"
    }

    object KeyValueList : Screen("key_value_list")
    object KeyValueEdit : Screen("key_value_edit?key={key}") {
        fun createRoute(key: String? = null): String {
            return if (key.isNullOrBlank()) {
                "key_value_edit"
            } else {
                "key_value_edit?key=${Uri.encode(key)}"
            }
        }
    }
}