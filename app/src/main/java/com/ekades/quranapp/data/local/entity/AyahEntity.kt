package com.ekades.quranapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ayah")
data class AyahEntity(
    @PrimaryKey(autoGenerate = true) val localId: Long = 0,
    val surahNomor: Int,
    val nomorAyat: Int,
    val textAr: String,
    val textTr: String?,
    val textIdn: String?
)
