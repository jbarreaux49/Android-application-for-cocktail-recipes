package com.example.appapi.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.appapi.Utils.Companion.FAV_TABLE

@Entity(tableName = FAV_TABLE)
data class Fav(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
)