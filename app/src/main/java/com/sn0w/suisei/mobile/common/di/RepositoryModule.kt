package com.sn0w.suisei.mobile.common.di

import com.sn0w.suisei.mobile.core.repository.AuthRepository
import com.sn0w.suisei.mobile.data.remote.repository.AuthRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository
}