package com.alizadeturkan.dashly.core.di

import com.alizadeturkan.dashly.data.repository.AuthRepositoryImpl
import com.alizadeturkan.dashly.data.repository.CategoryRepositoryImpl
import com.alizadeturkan.dashly.domain.repository.AuthRepository
import com.alizadeturkan.dashly.domain.repository.CategoryRepository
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
    abstract fun bindCategoryRepository(
        categoryRepositoryImpl: CategoryRepositoryImpl
    ): CategoryRepository

    @Binds
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository
}