package com.nutri.learningmvvmarchitecture.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.nutri.learningmvvmarchitecture.ui.keyvalue.KeyValueEditScreen
import com.nutri.learningmvvmarchitecture.ui.keyvalue.KeyValueListScreen
import com.nutri.learningmvvmarchitecture.ui.product.ProductDetailScreen
import com.nutri.learningmvvmarchitecture.ui.product.ProductListScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    contentPadding: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = Screen.ProductList.route
    ) {
        composable(route = Screen.ProductList.route) {
            ProductListScreen(
                viewModel = hiltViewModel(),
                onProductClick = { product ->
                    navController.navigate(Screen.ProductDetails.createRoute(product.id))
                },
                contentPadding = contentPadding
            )
        }
        composable(
            route = Screen.ProductDetails.route,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) {
            ProductDetailScreen(
                viewModel = hiltViewModel(),
                onBackClick = {
                    navController.popBackStack()
                },
                contentPadding = contentPadding
            )
        }

        composable(route = Screen.KeyValueList.route) {
            KeyValueListScreen(
                viewModel = hiltViewModel(),
                contentPadding = contentPadding,
                onAddClick = { navController.navigate(Screen.KeyValueEdit.createRoute()) },
                onEditClick = { key -> navController.navigate(Screen.KeyValueEdit.createRoute(key)) }
            )
        }

        composable(
            route = Screen.KeyValueEdit.route,
            arguments = listOf(
                navArgument("key") {
                    type = NavType.StringType
                    defaultValue = ""
                }
            )
        ) {
            KeyValueEditScreen(
                viewModel = hiltViewModel(),
                contentPadding = contentPadding,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}