package com.example.ekasistudentsmarkethub.data.repository

import com.example.ekasistudentsmarkethub.domain.model.Accommodation
import com.example.ekasistudentsmarkethub.domain.repository.AccommodationRepository
import com.example.ekasistudentsmarkethub.util.Resource
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AccommodationRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : AccommodationRepository {

    override fun getAccommodations(): Flow<Resource<List<Accommodation>>> = flow {
        emit(Resource.Loading())
        try {
            val snapshot = firestore.collection("accommodations").get().await()
            val list = snapshot.toObjects(Accommodation::class.java)
            emit(Resource.Success(list))
        } catch (e: Exception) {
            emit(Resource.Error(e.localizedMessage ?: "Failed to fetch accommodation"))
        }
    }

    override suspend fun getAccommodationById(id: String): Resource<Accommodation> {
        return try {
            val doc = firestore.collection("accommodations").document(id).get().await()
            val accommodation = doc.toObject(Accommodation::class.java)
            if (accommodation != null) Resource.Success(accommodation)
            else Resource.Error("Not found")
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Error")
        }
    }

    override suspend fun addAccommodation(accommodation: Accommodation): Resource<Unit> {
        return try {
            firestore.collection("accommodations").document(accommodation.id).set(accommodation).await()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Error")
        }
    }
}
