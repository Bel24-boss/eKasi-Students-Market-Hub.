package com.example.ekasistudentsmarkethub.di

import com.example.ekasistudentsmarkethub.data.repository.AccommodationRepositoryImpl
import com.example.ekasistudentsmarkethub.data.repository.AuthRepositoryImpl
import com.example.ekasistudentsmarkethub.data.repository.MarketplaceRepositoryImpl
import com.example.ekasistudentsmarkethub.data.repository.StorageRepositoryImpl
import com.example.ekasistudentsmarkethub.domain.repository.AccommodationRepository
import com.example.ekasistudentsmarkethub.domain.repository.AuthRepository
import com.example.ekasistudentsmarkethub.domain.repository.MarketplaceRepository
import com.example.ekasistudentsmarkethub.domain.repository.StorageRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindMarketplaceRepository(
        marketplaceRepositoryImpl: MarketplaceRepositoryImpl
    ): MarketplaceRepository

    @Binds
    @Singleton
    abstract fun bindStorageRepository(
        storageRepositoryImpl: StorageRepositoryImpl
    ): StorageRepository

    @Binds
    @Singleton
    abstract fun bindAccommodationRepository(
        accommodationRepositoryImpl: AccommodationRepositoryImpl
    ): AccommodationRepository
}
