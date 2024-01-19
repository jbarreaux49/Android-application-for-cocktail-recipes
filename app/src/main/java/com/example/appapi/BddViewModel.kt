package com.example.appapi

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.appapi.data.model.Fav
import com.example.appapi.data.model.Identifiant
import com.example.appapi.data.repository.AppRepository
import com.example.appapi.data.repository.SipRepository

class BddViewModel(private val repository: AppRepository) : ViewModel() {

    //Nécessaire pour afficher qui est connecté
    var cocktailUser: CocktailUser = CocktailUser()

    //Variable intéermédiaire
    var identifiant: MutableState<String> = mutableStateOf(cocktailUser.name)
    var isidentifiantValid: MutableState<Boolean> = mutableStateOf(false)
    var identifiantErrMsg: MutableState<String> = mutableStateOf("")

    var password: MutableState<String> = mutableStateOf(cocktailUser.password)
    var isPasswordValid: MutableState<Boolean> = mutableStateOf(false)
    var passwordErrMsg: MutableState<String> = mutableStateOf("")

    var confirmpasswordErrMsg: MutableState<String> = mutableStateOf("")
    var isConfirmPasswordValid: MutableState<Boolean> = mutableStateOf(false)
    var confirmer_password: MutableState<String> = mutableStateOf(cocktailUser.confirmpassword)



    //Vérification des variables intermediaires

    //Vérification pour la création de profil
    var isEnabledRegisterButtonCreer: MutableState<Boolean> = mutableStateOf(false)
    //Vérification pour la connexion
    var isEnabledRegisterButtonConnexion: MutableState<Boolean> = mutableStateOf(false)

    //Variable qui nous informe sur qui est connecté et si quelqu'un l'est
    var idUser: Int=-1
    var connecte: Boolean=false

    //Liste des fav du profil actuel
    var ListeFav by mutableStateOf(emptyList<Fav>())

    //Permet de choisir entre écran favoris/connexion/création de profil
    var screenconnexion by mutableStateOf(true)
    var screencree_profil by mutableStateOf(false)
    var screenfavoris by mutableStateOf(false)


    //Si true affiche message d'erreur pour création de profil
    var errormessage by mutableStateOf(false)
    //Si true affiche message d'erreur pour connexion
    var errormessageconnexion by mutableStateOf(false)


    init {
        Log.d("JB", "initialisation")
    }


    //Va permettre de cliquer sur le bouton de création de profil
    private fun shouldEnabledRegisterButtonCreer() {
        isEnabledRegisterButtonCreer.value = identifiantErrMsg.value.isEmpty()
               && passwordErrMsg.value.isEmpty()
                && identifiant.value.isNotEmpty()
                && password.value.isNotEmpty()
                && confirmer_password.value.isNotEmpty()
                && confirmpasswordErrMsg.value.isEmpty()
    }

    //Va permettre de cliquer sur le bouton de création de profil
    private fun shouldEnabledRegisterButtonConnexion() {
        isEnabledRegisterButtonConnexion.value = identifiantErrMsg.value.isEmpty()
                && passwordErrMsg.value.isEmpty()
                && identifiant.value.isNotEmpty()
                && password.value.isNotEmpty()
    }

    //Condition textfield identifiant
    fun validateUserName() {
        if (identifiant.value.length >= 15) {
            isidentifiantValid.value = false
            identifiantErrMsg.value = "User Name should be less than 10 chars"
        } else {
            isidentifiantValid.value = true
            identifiantErrMsg.value = ""
        }
        shouldEnabledRegisterButtonCreer()
        shouldEnabledRegisterButtonConnexion()
    }

    //Quand on souhaite déconnecter un profil
    fun deconnecter() {
        cocktailUser.name=""
        cocktailUser.password=""
        connecte=false
        idUser=-1
        screenconnexion=true
        screenfavoris=false
        screencree_profil=false

        identifiant.value=""
        password.value=""
        confirmer_password.value=""

        confirmpasswordErrMsg.value=""
        identifiantErrMsg.value=""
        passwordErrMsg.value=""

        ListeFav = emptyList()
    }

    //Condition sur le textfield du password
    fun validatePassword() {
        if (password.value == "") {
            isPasswordValid.value = false
            passwordErrMsg.value = "Password should be different of null"
        } else {
            isPasswordValid.value = true
            passwordErrMsg.value = ""
        }
        shouldEnabledRegisterButtonCreer()
        shouldEnabledRegisterButtonConnexion()
    }

    //Condition sur le textfield du confirm_password
    fun validate_confirm_Password() {
        if(password.value==confirmer_password.value) {
            isConfirmPasswordValid.value = true
            confirmpasswordErrMsg.value = ""
        } else {
            isConfirmPasswordValid.value = false
            confirmpasswordErrMsg.value = "Mot de passe différent du premier"
        }
        shouldEnabledRegisterButtonCreer()
    }


    //Enregistrer utilisateur local
    fun register() {
        cocktailUser.name = identifiant.value
        cocktailUser.password = password.value
    }

    //Pour vérifier si quelqu'un est connecté avant d'ajouter un favoris
    fun isConnected(): Boolean {
        if(idUser!=-1) {
            return true
        }
        else return false
    }


    //Fonction a appellé quand on souhaite créer un compte
    suspend fun addIdentifiant(identifiant: Identifiant) {
        repository.addIdentifiantToRoom(identifiant)
    }

    //Quand on souhaite ajouter un favoris dans la liste d'un utilisateur
    suspend fun addFav(fav:Fav){
        try {
            Log.d("test","${fav}")
            repository.addFav(fav)
            Log.d("SAM", "Fav added successfully!")
            // Additional code after successful addition, if needed
        } catch (e: Exception) {
            Log.e("SAM", "Error adding fav: ${e.message}")
            // Handle the error or display a message to the user
        }
        getFavwithID(idUser)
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

    // Fonction à appeler lorsque l'utilisateur veut se connecter
    // Elle va vérifier si le couple identifiant/mot de passe existe dans la base de données. Si oui, elle connecte l'utilisateur en modifiant la variable 'id' (elle va donner l'id de l'utilisateur)
    // Elle va également modifier le booléen 'connecte' qui va nous dire si quelqu'un est actuellement connecté ou non.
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
        try {
            ListeFav=repository.getFavwithIDFromRoom(id)
            Log.d("SAM", "Fav get successfully from room!")
            // Additional code after successful addition, if needed
        } catch (e: Exception) {
            Log.e("SAM", "Error getting favs: ${e.message}")
            // Handle the error or display a message to the user
        }
    }

    /**
     * @param id of a cocktail
     * @return True if id is in fav of the user False otherwise.
     */
    fun List<Fav>.containsId(id: Int): Boolean {
        return this.any { it.id == id }
    }

    class BddViewModelFactory(private val repository: SipRepository) : ViewModelProvider.Factory {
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
