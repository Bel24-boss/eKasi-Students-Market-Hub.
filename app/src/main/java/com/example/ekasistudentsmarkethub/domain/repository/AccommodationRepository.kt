package com.example.ekasistudentsmarkethub.domain.repository

import com.example.ekasistudentsmarkethub.domain.model.Accommodation
import com.example.ekasistudentsmarkethub.util.Resource
import kotlinx.coroutines.flow.Flow

interface AccommodationRepository {
    fun getAccommodations(): Flow<Resource<List<Accommodation>>>
    suspend fun getAccommodationById(id: String): Resource<Accommodation>
    suspend fun addAccommodation(accommodation: Accommodation): Resource<Unit>
}
