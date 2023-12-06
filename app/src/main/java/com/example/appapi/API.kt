package com.example.appapi

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query


const val BASE_URL = "https://www.thecocktaildb.com/"

val moshiBuilder = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()

private val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .addConverterFactory(MoshiConverterFactory.create(moshiBuilder))
    .build()

interface CocktailsAPIService {
    @GET("api/json/v1/1/search.php")
    suspend fun getCocktailsbyName(@Query("s") name: String): Cocktails
    @GET("api/json/v1/1/search.php")
    suspend fun getCocktailsbyFirstLetter(@Query("f") name: String): Cocktails
    @GET("api/json/v1/1/search.php")
    suspend fun searchIngredientByName(@Query("i") id: String): Cocktails
    @GET("api/json/v1/1/lookup.php")
    suspend fun fullCocktailById(@Query("i") id: String): Cocktails
    @GET("api/json/v1/1/lookup.php")
    suspend fun ingredientById(@Query("iid") id: String): Cocktails
    @GET("api/json/v1/1/random.php")
    suspend fun randomCocktail(): Cocktails
    @GET("api/json/v1/1/filter.php")
    suspend fun searchByIngredient(@Query("i") name: String): Cocktails
    @GET("api/json/v1/1/filter.php")
    suspend fun filterByalcoholic(@Query("a") name: String): Cocktails
    @GET("api/json/v1/1/filter.php")
    suspend fun filterByCategory(@Query("c") name: String): Cocktails
    @GET("api/json/v1/1/filter.php")
    suspend fun filterByGlass(@Query("g") name: String): Cocktails
    @GET("api/json/v1/1/list.php?c=list")
    suspend fun categorie1(): Cocktails
    @GET("api/json/v1/1/list.php?g=list")
    suspend fun categorie2(): Cocktails
    @GET("api/json/v1/1/list.php?i=list")
    suspend fun categorie3(): Cocktails
    @GET("api/json/v1/1/list.php?a=list")
    suspend fun categorie4(): Cocktails
}

object APIService{
    val retrofitCocktailsService : CocktailsAPIService by lazy {
        retrofit.create(CocktailsAPIService::class.java) }
}