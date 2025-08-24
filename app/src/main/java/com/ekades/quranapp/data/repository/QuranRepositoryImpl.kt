package com.ekades.quranapp.data.repository

import com.ekades.quranapp.data.local.AppDatabase
import com.ekades.quranapp.data.mapper.toAyahEntities
import com.ekades.quranapp.data.mapper.toDomain
import com.ekades.quranapp.data.mapper.toEntity
import com.ekades.quranapp.data.remote.QuranApi
import com.ekades.quranapp.domain.model.Ayah
import com.ekades.quranapp.domain.model.Surah
import com.ekades.quranapp.domain.repository.QuranRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuranRepositoryImpl @Inject constructor(
    private val db: AppDatabase,
    private val api: QuranApi
) : QuranRepository {

    override fun observeSurahList(): Flow<List<Surah>> =
        db.surahDao().observeAll().map { it.map { e -> e.toDomain() } }

    override fun observeSurahList(query: String): Flow<List<Surah>> {
        val q = "%${query.trim()}%"
        return db.surahDao().observeByQuery(q).map { it.map { e -> e.toDomain() } }
    }

    override suspend fun refreshSurahList() {
        val remote = api.getSurahList()
        db.surahDao().upsertAll(remote.map { it.toEntity() })
    }

    override fun observeSurahDetail(surahId: Int): Flow<List<Ayah>> =
        db.ayahDao().observeBySurah(surahId).map { it.map { e -> e.toDomain() } }

    override suspend fun refreshSurahDetail(surahId: Int) {
        val detail = api.getSurahDetail(surahId)
        db.ayahDao().clearForSurah(surahId)
        db.ayahDao().upsertAll(detail.toAyahEntities())
    }
}