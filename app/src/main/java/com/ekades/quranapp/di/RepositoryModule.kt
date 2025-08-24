package com.ekades.quranapp.di

import com.ekades.quranapp.data.local.AppDatabase
import com.ekades.quranapp.data.remote.QuranApi
import com.ekades.quranapp.data.repository.QuranRepositoryImpl
import com.ekades.quranapp.domain.repository.QuranRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides @Singleton
    fun provideQuranRepo(db: AppDatabase, api: QuranApi): QuranRepository =
        QuranRepositoryImpl(db, api)
}