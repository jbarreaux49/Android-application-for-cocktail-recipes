package com.example.appapi

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.appapi.data.model.Identifiant
import com.example.appapi.data.model.Fav
import com.example.appapi.data.repository.TacRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.count
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BddViewModel(private val repository: TacRepository) : ViewModel() {

    //Nécessaire pour afficher qui est connecté
    var cocktailUser: CocktailUser = CocktailUser()

    //Variable intéermédiaire
    var identifiant: MutableState<String> = mutableStateOf(cocktailUser.name)
    var isidentifiantValid: MutableState<Boolean> = mutableStateOf(false)
    var identifiantErrMsg: MutableState<String> = mutableStateOf("")

    var password: MutableState<String> = mutableStateOf(cocktailUser.password)
    var isPasswordValid: MutableState<Boolean> = mutableStateOf(false)
    var passwordErrMsg: MutableState<String> = mutableStateOf("")

    //Vérification des variables intermediaire
    var isEnabledRegisterButton: MutableState<Boolean> = mutableStateOf(false)

    //Variable qui nous informe sur qui est connecté et quelqu'un l'est
    var idUser: Int=-1
    var connecte: Boolean=false

    //Liste des fav du profil actuel
    var ListeFav: List<Fav> = emptyList()




    init {
        Log.d("JB", "initialisation")
    }

    private fun shouldEnabledRegisterButton() {
        isEnabledRegisterButton.value = identifiantErrMsg.value.isEmpty()
               && passwordErrMsg.value.isEmpty()
                && identifiant.value.isNotEmpty()
                && password.value.isNotEmpty()
    }

    //Condition que l'on souhaite demander lorsque qu'on créée un profil pour l'identifiant
    fun validateUserName() {
        if (identifiant.value.length >= 15) {
            isidentifiantValid.value = false
            identifiantErrMsg.value = "User Name should be less than 10 chars"
        } else {
            isidentifiantValid.value = true
            identifiantErrMsg.value = ""
        }
        shouldEnabledRegisterButton()
    }

    //Quand on souhaite déconnecter un profil
    fun deconnecter() {
        cocktailUser.name=""
        cocktailUser.password=""
        connecte=false
        idUser=-1
    }

    //Condition que l'on souhaite demander lorsque qu'on créée un profil pour le password
    fun validatePassword() {
        if (password.value == "") {
            isPasswordValid.value = false
            passwordErrMsg.value = "Password should be different of null"
        } else {
            isPasswordValid.value = true
            passwordErrMsg.value = ""
        }
        shouldEnabledRegisterButton()
    }

    fun register() {
        cocktailUser.name = identifiant.value
        cocktailUser.password = password.value
    }

    fun allowaddfav(): Boolean{
        if(idUser!=-1) {
            return true
        }
        else return false
    }


    //Fonction a appellé quand on souhaite créer un compte
    suspend fun addIdentifiant(identifiant: Identifiant) {
        repository.addIdentifiantToRoom(identifiant)
    }

    //Qaund on souhaite ajouter un favoris dans la liste d'un utilisateur
    suspend fun addFav(fav:Fav){
        repository.addFav(fav)
    }

    //On regarde s'il existe déjà un utilisateur avec un identifiant
    //A utiliser dans les conditions d'inscription
    suspend fun verificationIdentifiant(id: String): Boolean {
        var verif = repository.verificationIdentifiant(id)
        if(verif==null) {
            return true;
        }
        else {
            return false;
        }
    }

    //Fonction a appellé quand l'utilsateur veut se connecter
    //Elle va vérifier si le couple identifiant motdepasse existe dans la base de donnée. Si oui elle connecte l'utilistaeur en modifiant la variable id (va donner l'id de l'user)
    //Et va également modifier le boolean connecte qui va nous dire si on a actuellement quelque'un de connecter ou non
    suspend fun verificationUser(id: String, password: String): Boolean {
        var verif = repository.verificationUser(id,password)
        if(verif!=null) {
            connecte=true;
            idUser=verif.id
            return true;
        }
        else {
            return false;
        }
    }

    //Obtenir tous les favoris d'un utilisateur
    suspend fun getFavwithID(id: Int){
        ListeFav=repository.getFavwithIDFromRoom(id)
    }

    class BddViewModelFactory(private val repository: TacRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            Log.d(
                "JB",
                "testViewModel"
            )
            if (modelClass.isAssignableFrom(BddViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return BddViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
