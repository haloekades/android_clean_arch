package com.ekades.quranapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class SurahDetailDto(
    val nomor: Int,
    val nama: String,
    @SerializedName("nama_latin") val namaLatin: String,
    @SerializedName("jumlah_ayat") val jumlahAyat: Int,
    @SerializedName("tempat_turun") val tempatTurun: String,
    val arti: String,
    val deskripsi: String? = null,
    val audio: String? = null,
    val ayat: List<AyahDto> = emptyList()
)

data class AyahDto(
    val id: Int,
    val surah: Int,
    val nomor: Int,
    @SerializedName("ar") val ar: String,
    @SerializedName("tr") val tr: String? = null,
    @SerializedName("idn") val idn: String? = null
)
