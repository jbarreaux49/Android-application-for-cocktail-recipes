package com.example.appapi

import android.app.Application
import android.util.Log
import com.example.appapi.data.dao.TacDao
import com.example.appapi.data.db.TacDataBase
import com.example.appapi.data.repository.SipRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class CocktailsApplication : Application() {
    init {
        Log.d("JB", "CocktailsApplication initialized")
    }

    val applicationScope = CoroutineScope(SupervisorJob())
    val database: TacDataBase by lazy {
        Log.d("CocktailsApplication", "Creating database instance")
        TacDataBase.getDatabase(this)
    }

    val tacDao: TacDao by lazy {
        Log.d("CocktailsApplication", "Creating TacDao instance")
        database.tacDao()
    }

    val repository: SipRepository by lazy {
        Log.d("CocktailsApplication", "Creating TacRepository instance")
        SipRepository(tacDao)
    }
}
