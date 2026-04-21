package com.example.ekasistudentsmarkethub.data.repository

import android.net.Uri
import com.example.ekasistudentsmarkethub.domain.repository.StorageRepository
import com.example.ekasistudentsmarkethub.util.Resource
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class StorageRepositoryImpl @Inject constructor(
    private val storage: FirebaseStorage
) : StorageRepository {
    override suspend fun uploadImage(uri: Uri, path: String): Resource<String> {
        return try {
            val ref = storage.reference.child(path)
            ref.putFile(uri).await()
            val downloadUrl = ref.downloadUrl.await()
            Resource.Success(downloadUrl.toString())
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Upload failed")
        }
    }
}
