package com.ekades.quranapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ekades.quranapp.data.local.entity.AyahEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AyahDao {
    @Query("SELECT * FROM ayah WHERE surahNomor = :surah ORDER BY nomorAyat")
    fun observeBySurah(surah: Int): Flow<List<AyahEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(list: List<AyahEntity>)

    @Query("DELETE FROM ayah WHERE surahNomor = :surah")
    suspend fun clearForSurah(surah: Int)
}