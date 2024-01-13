package com.example.appapi.data.repository


import android.util.Log
import com.example.appapi.data.dao.TacDao
import com.example.appapi.data.model.Identifiant
import com.example.appapi.data.model.Fav
import kotlinx.coroutines.flow.Flow



// permet de définir un nouveau type sans créer une classe de données car juste une liste à gérer
typealias identifiants = List<Identifiant>

// Le Repository est une classe, mais créée une seule fois lors du lancement de l'application (cf. BookApplication)
class SipRepository(private val tacDao: TacDao) : AppRepository {
    init {
        Log.d("JB", "TacRepository init")
    }
    override fun getIdentifiantFromRoom(): Flow<identifiants> {
        Log.d(
            "JB",
            "identifiableROom"
        )
        return tacDao.getIdentifiant()
    }
    override suspend fun addIdentifiantToRoom(identifiant: Identifiant){
        tacDao.addIdentifiant(identifiant)
    }

    override suspend fun addFav(fav:Fav) {
        tacDao.addFav(fav)
    }

    override suspend fun getFavwithIDFromRoom(id: Int): List<Fav> {
        return tacDao.getFavwithIDFromRoom(id)
    }

    override suspend fun verificationUser(id: String, password: String): Identifiant {
        return tacDao.verificationUser(id,password)
    }

    override suspend fun verificationIdentifiant(id:String): Identifiant {
        return tacDao.verificationIdentifiant(id)
    }

}
