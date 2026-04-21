package com.example.ekasistudentsmarkethub.domain.repository

import com.example.ekasistudentsmarkethub.domain.model.Product
import com.example.ekasistudentsmarkethub.util.Resource
import kotlinx.coroutines.flow.Flow

interface MarketplaceRepository {
    fun getProducts(): Flow<Resource<List<Product>>>
    suspend fun addProduct(product: Product): Resource<Unit>
    suspend fun getProductById(id: String): Resource<Product>
}
