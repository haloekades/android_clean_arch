package com.ekades.quranapp.presentation.ui


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ekades.quranapp.domain.model.Ayah
import com.ekades.quranapp.presentation.viewmodel.SurahDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SurahDetailScreen(surahId: Int, surahName: String, vm: SurahDetailViewModel = hiltViewModel()) {
    LaunchedEffect(surahId) { vm.load(surahId) }
    val items by vm.items.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text(surahName) }) }) { pad ->
        LazyColumn(Modifier.padding(pad).fillMaxSize()) {
            items(items) { a -> AyahRow(a) }
        }
    }
}

@Composable
private fun AyahRow(a: Ayah) {
    Column(Modifier.fillMaxWidth().padding(12.dp)) {
        Text(text = a.ar, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(6.dp))
        a.tr?.let { Text(text = it, style = MaterialTheme.typography.bodyMedium) }
        a.idn?.let { Text(text = it, style = MaterialTheme.typography.bodySmall) }
        Divider(Modifier.padding(top = 8.dp))
    }
}