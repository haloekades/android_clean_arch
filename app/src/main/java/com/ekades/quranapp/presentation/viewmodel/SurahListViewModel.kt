package com.ekades.quranapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ekades.quranapp.domain.model.Surah
import com.ekades.quranapp.domain.usecase.GetSurahListUseCase
import com.ekades.quranapp.domain.usecase.RefreshSurahListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class SurahListViewModel @Inject constructor(
    private val getList: GetSurahListUseCase,
    private val refresh: RefreshSurahListUseCase
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val surahList: StateFlow<List<Surah>> = _query
        .debounce(250)
        .distinctUntilChanged()
        .flatMapLatest { q ->
            if (q.isBlank()) getList() else getList(q)
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    init {
        viewModelScope.launch {
            _isLoading.value = true
            try { refresh() } finally { _isLoading.value = false }
        }
    }

    fun setQuery(q: String) { _query.value = q }
    fun refreshNow() {
        viewModelScope.launch {
            _isLoading.value = true
            try { refresh() } finally { _isLoading.value = false }
        }
    }
}