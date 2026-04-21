package com.example.ekasistudentsmarkethub.domain.model

data class Tool(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val rentalPricePerDay: Double = 0.0,
    val imageUrl: String = "",
    val ownerId: String = "",
    val isAvailable: Boolean = true,
    val category: String = "" // Calculator, Laptop, Lab Coat, etc.
)
