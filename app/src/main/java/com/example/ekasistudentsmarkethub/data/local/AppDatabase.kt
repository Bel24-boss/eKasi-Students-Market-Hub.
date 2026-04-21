package com.example.ekasistudentsmarkethub.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.ekasistudentsmarkethub.data.local.dao.ProductDao
import com.example.ekasistudentsmarkethub.data.local.entity.ProductEntity

@Database(
    entities = [ProductEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
}
