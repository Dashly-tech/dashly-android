package com.alizadeturkan.dashly.core.di

import com.alizadeturkan.dashly.data.repository.AuthRepositoryImpl
import com.alizadeturkan.dashly.data.repository.CartRepositoryImpl
import com.alizadeturkan.dashly.data.repository.CategoryRepositoryImpl
import com.alizadeturkan.dashly.data.repository.MenuRepositoryImpl
import com.alizadeturkan.dashly.data.repository.RestaurantRepositoryImpl
import com.alizadeturkan.dashly.domain.repository.AuthRepository
import com.alizadeturkan.dashly.domain.repository.CartRepository
import com.alizadeturkan.dashly.domain.repository.CategoryRepository
import com.alizadeturkan.dashly.domain.repository.MenuRepository
import com.alizadeturkan.dashly.domain.repository.RestaurantRepository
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

    @Binds
    @Singleton
    abstract fun bindRestaurantRepository(
        impl: RestaurantRepositoryImpl
    ): RestaurantRepository

    @Binds
    @Singleton
    abstract fun bindMenuRepository(
        impl: MenuRepositoryImpl
    ): MenuRepository

    @Binds
    @Singleton
    abstract fun bindCartRepository(
        impl: CartRepositoryImpl
    ): CartRepository

}
