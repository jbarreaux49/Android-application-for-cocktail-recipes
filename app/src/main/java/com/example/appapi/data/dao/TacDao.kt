package com.example.appapi.data.dao

import androidx.compose.runtime.MutableState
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
//commit error message
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addIdentifiant(identifiant: Identifiant)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFav(fav: Fav)

    @Query("SELECT * FROM $FAV_TABLE WHERE $FAV_TABLE.id = :id")
    suspend fun getFavwithIDFromRoom(id: Int): List<Fav>

    @Query("SELECT * FROM $IDENTIFIANT_TABLE WHERE $IDENTIFIANT_TABLE.identifiant = :id AND $IDENTIFIANT_TABLE.mdp = :password")
    suspend fun verificationUser(id: String, password: String): Identifiant

    @Query("SELECT * FROM $IDENTIFIANT_TABLE WHERE $IDENTIFIANT_TABLE.identifiant = :id")
    suspend fun verificationIdentifiant(id: String): Identifiant
}