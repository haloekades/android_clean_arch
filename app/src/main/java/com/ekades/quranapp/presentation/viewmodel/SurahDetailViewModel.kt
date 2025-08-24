package com.ekades.quranapp.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ekades.quranapp.domain.model.Ayah
import com.ekades.quranapp.domain.usecase.GetSurahDetailUseCase
import com.ekades.quranapp.domain.usecase.RefreshSurahDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SurahDetailViewModel @Inject constructor(
    private val getDetail: GetSurahDetailUseCase,
    private val refreshDetail: RefreshSurahDetailUseCase
) : ViewModel() {
    private val _items = MutableStateFlow<List<Ayah>>(emptyList())
    val items: StateFlow<List<Ayah>> = _items.asStateFlow()

    fun load(surahId: Int) {
        viewModelScope.launch { refreshDetail(surahId) }
        viewModelScope.launch {
            getDetail(surahId).collect { _items.value = it }
        }
    }
}