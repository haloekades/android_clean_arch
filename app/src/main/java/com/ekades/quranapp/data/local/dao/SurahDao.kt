package com.ekades.quranapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ekades.quranapp.data.local.entity.SurahEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SurahDao {
    @Query("SELECT * FROM surah ORDER BY nomor")
    fun observeAll(): Flow<List<SurahEntity>>

    @Query("SELECT * FROM surah WHERE namaLatin LIKE :q OR nama LIKE :q OR arti LIKE :q ORDER BY nomor")
    fun observeByQuery(q: String): Flow<List<SurahEntity>>

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun upsertAll(list: List<SurahEntity>)

    @Query("DELETE FROM surah")
    suspend fun clear()
}