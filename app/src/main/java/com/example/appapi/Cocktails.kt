package com.example.appapi

import com.squareup.moshi.Json


data class Cocktails(
    @Json(name = "drinks")
    var drinks: List<Cocktail>
)