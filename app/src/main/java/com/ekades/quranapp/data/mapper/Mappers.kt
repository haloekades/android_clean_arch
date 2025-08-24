package com.ekades.quranapp.data.mapper

import com.ekades.quranapp.data.local.entity.AyahEntity
import com.ekades.quranapp.data.local.entity.SurahEntity
import com.ekades.quranapp.data.remote.dto.AyahDto
import com.ekades.quranapp.data.remote.dto.SurahDetailDto
import com.ekades.quranapp.data.remote.dto.SurahDto
import com.ekades.quranapp.domain.model.Ayah
import com.ekades.quranapp.domain.model.Surah

fun SurahDto.toEntity() = SurahEntity(
    nomor = nomor,
    nama = nama,
    namaLatin = namaLatin,
    jumlahAyat = jumlahAyat,
    tempatTurun = tempatTurun,
    arti = arti,
    deskripsi = deskripsi,
    audio = audio
)

fun SurahEntity.toDomain() = Surah(
    nomor = nomor,
    nama = nama,
    namaLatin = namaLatin,
    jumlahAyat = jumlahAyat,
    tempatTurun = tempatTurun,
    arti = arti,
    deskripsi = deskripsi,
    audio = audio
)

fun SurahDetailDto.toAyahEntities(): List<AyahEntity> = ayat.map {
    AyahEntity(
        surahNomor = nomor,
        nomorAyat = it.nomor,
        textAr = it.ar,
        textTr = it.tr,
        textIdn = it.idn
    )
}

fun AyahEntity.toDomain() = Ayah(nomor = nomorAyat, ar = textAr, tr = textTr, idn = textIdn)

fun AyahDto.toDomain() = Ayah(nomor = nomor, ar = ar, tr = tr, idn = idn)