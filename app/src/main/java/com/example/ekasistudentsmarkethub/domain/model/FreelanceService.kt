package com.example.ekasistudentsmarkethub.domain.model

data class FreelanceService(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val priceRange: String = "",
    val providerId: String = "",
    val category: String = "", // Design, Coding, Hair, etc.
    val rating: Double = 0.0
)
