package com.ekades.quranapp.domain.usecase

import com.ekades.quranapp.domain.repository.QuranRepository
import javax.inject.Inject

class RefreshSurahDetailUseCase @Inject constructor(private val repo: QuranRepository) {
    suspend operator fun invoke(surahId: Int) {
        repo.refreshSurahDetail(surahId)
    }
}