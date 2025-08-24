package com.ekades.quranapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ekades.quranapp.data.local.dao.AyahDao
import com.ekades.quranapp.data.local.dao.SurahDao
import com.ekades.quranapp.data.local.entity.AyahEntity
import com.ekades.quranapp.data.local.entity.SurahEntity

@Database(entities = [SurahEntity::class, AyahEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun surahDao(): SurahDao
    abstract fun ayahDao(): AyahDao
}