package com.example.gebi_3tie_mobile.Home.Data.api

import com.example.gebi_3tie_mobile.Home.Data.model.CatFactModel
import retrofit2.http.GET

interface CatFactApiService {
    @GET("fact")
    suspend fun getCatFact(): CatFactModel
}