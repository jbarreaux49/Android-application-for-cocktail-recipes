package com.example.appapi.data.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.appapi.Utils.Companion.FAV_TABLE

@Entity(
    tableName = FAV_TABLE,
    primaryKeys = ["id", "id_cocktail"],
    indices = [Index(value = ["id", "id_cocktail"], unique = true)]
)
data class Fav(
    val id: Int,
    val id_cocktail: String,
    val name: String,
    val adresseimage: String,
    val date: String,
    val categorie: String,
    val difficulte: Int
)
