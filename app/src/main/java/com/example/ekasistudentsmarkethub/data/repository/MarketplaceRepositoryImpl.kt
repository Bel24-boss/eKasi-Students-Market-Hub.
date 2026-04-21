package com.example.ekasistudentsmarkethub.data.repository

import com.example.ekasistudentsmarkethub.data.local.dao.ProductDao
import com.example.ekasistudentsmarkethub.data.local.entity.ProductEntity
import com.example.ekasistudentsmarkethub.domain.model.Product
import com.example.ekasistudentsmarkethub.domain.repository.MarketplaceRepository
import com.example.ekasistudentsmarkethub.util.Resource
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class MarketplaceRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val productDao: ProductDao
) : MarketplaceRepository {

    override fun getProducts(): Flow<Resource<List<Product>>> = flow {
        emit(Resource.Loading())
        
        // Emit local data first
        productDao.getAllProducts().map { entities ->
            entities.map { it.toProduct() }
        }.collect { localProducts ->
            emit(Resource.Success(localProducts))
        }

        try {
            // Fetch from Firestore
            val snapshot = firestore.collection("products").get().await()
            val remoteProducts = snapshot.toObjects(Product::class.java)
            
            // Update local database
            productDao.deleteAllProducts()
            productDao.insertProducts(remoteProducts.map { it.toEntity() })
            
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "An error occurred"))
        }
    }

    override suspend fun addProduct(product: Product): Resource<Unit> {
        return try {
            firestore.collection("products").add(product).await()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Could not add product")
        }
    }

    override suspend fun getProductById(id: String): Resource<Product> {
        return try {
            val snapshot = firestore.collection("products").document(id).get().await()
            val product = snapshot.toObject(Product::class.java)
            if (product != null) Resource.Success(product)
            else Resource.Error("Product not found")
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "An error occurred")
        }
    }
}

// Extension functions to convert between Entity and Domain Model
fun ProductEntity.toProduct() = Product(id, name, description, price, imageUrl, sellerId, category, timestamp)
fun Product.toEntity() = ProductEntity(id, name, description, price, imageUrl, sellerId, category, timestamp)
