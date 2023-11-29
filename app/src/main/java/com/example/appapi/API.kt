package com.example.appapi

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET


const val BASE_URL = "https://www.thecocktaildb.com/"

val moshiBuilder = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()

private val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .addConverterFactory(MoshiConverterFactory.create(moshiBuilder))
    .build()

interface CocktailsAPIService {
    @GET("api/json/v1/1/search.php?s=margarita")
    suspend fun getCocktails(): Cocktails
}

object APIService{
    val retrofitPhotosService : CocktailsAPIService by lazy {
        retrofit.create(CocktailsAPIService::class.java) }
}