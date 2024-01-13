package com.example.appapi.data.repository

import com.example.appapi.data.model.Fav
import com.example.appapi.data.model.Identifiant
import kotlinx.coroutines.flow.Flow


interface AppRepository {
    fun getIdentifiantFromRoom(): Flow<identifiants>
    suspend fun addIdentifiantToRoom(identifiant: Identifiant)
    suspend fun addFav(fav: Fav)
    suspend fun getFavwithIDFromRoom(id: Int): List<Fav>
    suspend fun verificationUser(id: String, password: String): Identifiant
    suspend fun verificationIdentifiant(id: String): Identifiant

}

