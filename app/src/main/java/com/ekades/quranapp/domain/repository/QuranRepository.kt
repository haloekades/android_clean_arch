package com.ekades.quranapp.domain.repository

import com.ekades.quranapp.domain.model.Ayah
import com.ekades.quranapp.domain.model.Surah
import kotlinx.coroutines.flow.Flow

interface QuranRepository {
    fun observeSurahList(): Flow<List<Surah>>
    fun observeSurahList(query: String): Flow<List<Surah>>
    suspend fun refreshSurahList()

    fun observeSurahDetail(surahId: Int): Flow<List<Ayah>>
    suspend fun refreshSurahDetail(surahId: Int)
}