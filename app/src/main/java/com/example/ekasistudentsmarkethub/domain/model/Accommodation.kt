package com.example.ekasistudentsmarkethub.domain.model

data class Accommodation(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val pricePerMonth: Double = 0.0,
    val distanceToCampus: Double = 0.0, // in km
    val imageUrl: String = "",
    val ownerId: String = "",
    val isAvailable: Boolean = true,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val safetyRating: Int = 0
)
