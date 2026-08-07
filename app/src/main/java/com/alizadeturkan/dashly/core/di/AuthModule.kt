package com.alizadeturkan.dashly.core.di

import com.alizadeturkan.dashly.data.repository.AuthRepositoryImpl
import com.alizadeturkan.dashly.domain.repository.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

// NOT: köhnə yer `presentation.auth.register` idi — CategoryModule/CartModule
// ilə eyni konvensiyaya (core.di) köçürüldü.
@Module
@InstallIn(SingletonComponent::class)
abstract class AuthModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository
}