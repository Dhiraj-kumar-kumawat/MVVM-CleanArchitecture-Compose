package com.dcom.testproject.di

import com.dcom.testproject.data.remote.repository.ProductRepositoryImpl
import com.dcom.testproject.domain.repository.ProductRepository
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
    abstract fun bindsProductRepository(productRepositoryImpl: ProductRepositoryImpl): ProductRepository
}