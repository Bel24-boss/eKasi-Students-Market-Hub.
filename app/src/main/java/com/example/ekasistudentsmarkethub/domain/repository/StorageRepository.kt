package com.example.ekasistudentsmarkethub.domain.repository

import android.net.Uri
import com.example.ekasistudentsmarkethub.util.Resource

interface StorageRepository {
    suspend fun uploadImage(uri: Uri, path: String): Resource<String>
}
