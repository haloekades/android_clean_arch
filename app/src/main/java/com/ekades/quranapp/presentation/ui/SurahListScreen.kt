package com.ekades.quranapp.presentation.ui


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ekades.quranapp.domain.model.Surah
import com.ekades.quranapp.presentation.viewmodel.SurahListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SurahListScreen(onItemClick: (Int, String) -> Unit, vm: SurahListViewModel = hiltViewModel()) {
    val query by vm.query.collectAsState()
    val list by vm.surahList.collectAsState()
    val loading by vm.isLoading.collectAsState()

    Scaffold(topBar = {
        TopAppBar(title = { Text("Daftar Surat") }, actions = {
            IconButton(onClick = { vm.refreshNow() }) { Icon(Icons.Default.Refresh, contentDescription = null) }
        })
    }) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            OutlinedTextField(
                value = query,
                onValueChange = vm::setQuery,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                label = { Text("Search Surah") },
                singleLine = true
            )

            if (loading) LinearProgressIndicator(Modifier.fillMaxWidth())

            LazyColumn(Modifier.fillMaxSize()) {
                items(list) { s -> SurahRow(s, onItemClick) }
            }
        }
    }
}

@Composable
private fun SurahRow(surah: Surah, onClick: (Int, String) -> Unit) {
    Column(Modifier
        .fillMaxWidth()
        .clickable { onClick(surah.nomor, surah.namaLatin) }
        .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Text(text = "${surah.nomor}. ${surah.namaLatin}", style = MaterialTheme.typography.titleMedium)
        Text(text = "${surah.tempatTurun} • ${surah.jumlahAyat} ayat • ${surah.arti}", style = MaterialTheme.typography.bodySmall)
    }
}