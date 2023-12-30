package com.example.appapi.data.repository


import android.util.Log
import com.example.appapi.data.dao.TacDao
import com.example.appapi.data.model.Identifiant
import com.example.appapi.data.model.Fav
import kotlinx.coroutines.flow.Flow



// permet de définir un nouveau type sans créer une classe de données car juste une liste à gérer
typealias identifiants = List<Identifiant>

// Le Repository est une classe, mais créée une seule fois lors du lancement de l'application (cf. BookApplication)
class TacRepository(private val tacDao: TacDao) {
    init {
        Log.d("JB", "TacRepository init")
    }
    fun getIdentifiantFromRoom(): Flow<identifiants> {
        Log.d(
            "JB",
            "identifiableROom"
        )
        return tacDao.getIdentifiant()
    }
    suspend fun addIdentifiantToRoom(identifiant: Identifiant){
        tacDao.addIdentifiant(identifiant)
    }

}
