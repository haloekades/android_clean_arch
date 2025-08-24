package com.ekades.quranapp

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ekades.quranapp.presentation.ui.SurahDetailScreen
import com.ekades.quranapp.presentation.ui.SurahListScreen
import com.ekades.quranapp.presentation.viewmodel.SurahDetailViewModel
import com.ekades.quranapp.presentation.viewmodel.SurahListViewModel

@Composable
fun QuranAppNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "surah_list"
    ) {
        composable("surah_list") {
            val vm: SurahListViewModel = hiltViewModel()
            SurahListScreen(
                vm = vm,
                onItemClick = { id, name ->
                    navController.navigate("surah_detail/$id/$name")
                }
            )
        }
        composable(
            route = "surah_detail/{id}/{name}",
            arguments = listOf(
                navArgument("id") { type = NavType.IntType },
                navArgument("name") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val vm: SurahDetailViewModel = hiltViewModel()
            val surahId = backStackEntry.arguments?.getInt("id") ?: 0
            val surahName = backStackEntry.arguments?.getString("name") ?: ""
            SurahDetailScreen(
                surahId = surahId,
                surahName = surahName,
                vm = vm
            )
        }
    }
}