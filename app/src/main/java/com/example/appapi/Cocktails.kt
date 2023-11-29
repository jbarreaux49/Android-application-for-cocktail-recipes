package com.example.appapi

import com.squareup.moshi.Json


data class Cocktails(
    @Json(name = "drinks")
    val drinks: List<Cocktail>
)