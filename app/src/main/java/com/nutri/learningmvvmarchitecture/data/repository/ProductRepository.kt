package com.nutri.learningmvvmarchitecture.data.repository

import com.nutri.learningmvvmarchitecture.data.model.Product
import com.nutri.learningmvvmarchitecture.data.remote.ApiService
import javax.inject.Inject
import javax.inject.Singleton

interface ProductRepository {
    suspend fun getProducts(): Result<List<Product>>
    suspend fun getProduct(id: Int): Result<Product>
}

@Singleton
class ProductRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : ProductRepository {

    override suspend fun getProducts(): Result<List<Product>> {
        return try {
            val response = apiService.getProducts()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getProduct(id: Int): Result<Product> {
        return try {
            val response = apiService.getProduct(id)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}