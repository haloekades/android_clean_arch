package com.ekades.quranapp.domain.usecase

import com.ekades.quranapp.domain.model.Ayah
import com.ekades.quranapp.domain.repository.QuranRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSurahDetailUseCase @Inject constructor(private val repo: QuranRepository) {
    operator fun invoke(surahId: Int): Flow<List<Ayah>> {
        return repo.observeSurahDetail(surahId)
    }
}