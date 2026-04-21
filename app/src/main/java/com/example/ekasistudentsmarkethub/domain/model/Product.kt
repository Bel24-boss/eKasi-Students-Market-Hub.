package com.example.ekasistudentsmarkethub.domain.model

data class Product(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val price: Double = 0.0,
    val imageUrl: String = "",
    val sellerId: String = "",
    val category: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
