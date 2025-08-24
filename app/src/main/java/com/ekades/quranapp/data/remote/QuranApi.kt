package com.ekades.quranapp.data.remote

import com.ekades.quranapp.data.remote.dto.SurahDetailDto
import com.ekades.quranapp.data.remote.dto.SurahDto
import retrofit2.http.GET
import retrofit2.http.Path

interface QuranApi {
    @GET("api/surat")
    suspend fun getSurahList(): List<SurahDto>

    @GET("api/surat/{id}")
    suspend fun getSurahDetail(@Path("id") id: Int): SurahDetailDto
}