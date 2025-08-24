package com.ekades.quranapp.domain.usecase

import com.ekades.quranapp.domain.model.Surah
import com.ekades.quranapp.domain.repository.QuranRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSurahListUseCase @Inject constructor(private val repo: QuranRepository) {
    operator fun invoke(): Flow<List<Surah>> = repo.observeSurahList()
    operator fun invoke(query: String): Flow<List<Surah>> = repo.observeSurahList(query)
}