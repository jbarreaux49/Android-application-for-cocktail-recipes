package com.example.appapi.data.repository

import com.example.appapi.data.model.Fav
import com.example.appapi.data.model.Identifiant
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Use it only for previews
 */
class FakeRepository: AppRepository {
    override fun getIdentifiantFromRoom(): Flow<identifiants> {
        return flowOf()
    }

    override suspend fun addIdentifiantToRoom(identifiant: Identifiant) {

    }

    override suspend fun addFav(fav: Fav) {

    }

    override suspend fun getFavwithIDFromRoom(id: Int): List<Fav> {
        return emptyList()
    }

    override suspend fun verificationUser(id: String, password: String): Identifiant {
        return Identifiant("fakeUserId", "fakeUserPw")
    }

    override suspend fun verificationIdentifiant(id: String): Identifiant {
        return Identifiant("fakeUserId", "fakeUserPw")
    }
}