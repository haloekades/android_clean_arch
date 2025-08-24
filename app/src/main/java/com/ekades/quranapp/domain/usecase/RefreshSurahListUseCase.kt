package com.ekades.quranapp.domain.usecase

import com.ekades.quranapp.domain.repository.QuranRepository
import javax.inject.Inject

class RefreshSurahListUseCase @Inject constructor(private val repo: QuranRepository) {
    suspend operator fun invoke() = repo.refreshSurahList()
}