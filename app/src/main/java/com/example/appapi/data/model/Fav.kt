package com.example.appapi.data.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.appapi.Utils.Companion.FAV_TABLE

@Entity(
    tableName = FAV_TABLE,
    primaryKeys = ["id", "cokctail"],
    indices = [Index(value = ["id", "cokctail"], unique = true)]
)
data class Fav(
    val id: Int,
    val cokctail: String
)
