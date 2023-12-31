package com.example.appapi.data.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.appapi.Utils.Companion.IDENTIFIANT_TABLE

@Entity(tableName = IDENTIFIANT_TABLE, indices = [Index(value = ["id"], unique = true)])
data class Identifiant(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val identifiant: String,
    val mdp: String
) {
    constructor(identifiant: String, mdp: String) : this(0, identifiant, mdp)
}
