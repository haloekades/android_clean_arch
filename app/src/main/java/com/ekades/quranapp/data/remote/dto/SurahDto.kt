package com.ekades.quranapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class SurahDto(
    val nomor: Int,
    val nama: String,
    @SerializedName("nama_latin") val namaLatin: String,
    @SerializedName("jumlah_ayat") val jumlahAyat: Int,
    @SerializedName("tempat_turun") val tempatTurun: String,
    val arti: String,
    val deskripsi: String? = null,
    val audio: String? = null
)