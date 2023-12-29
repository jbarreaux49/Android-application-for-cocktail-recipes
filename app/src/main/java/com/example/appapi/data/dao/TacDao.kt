package com.example.appapi.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.appapi.Utils.Companion.IDENTIFIANT_TABLE
import com.example.appapi.Utils.Companion.FAV_TABLE
import com.example.appapi.data.model.Identifiant
import com.example.appapi.data.model.Fav
import com.example.appapi.data.repository.identifiants
import kotlinx.coroutines.flow.Flow

@Dao
interface TacDao {
    @Query("SELECT * FROM $IDENTIFIANT_TABLE")
    fun getIdentifiant(): Flow<identifiants>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addIdentifiant(identifiant: Identifiant)
}