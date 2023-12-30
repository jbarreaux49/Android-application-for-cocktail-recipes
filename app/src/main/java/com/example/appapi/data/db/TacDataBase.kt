package com.example.appapi.data.db

import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.appapi.Utils.Companion.TAC_DATABASE
import com.example.appapi.data.dao.TacDao
import com.example.appapi.data.model.Identifiant
import com.example.appapi.data.model.Fav
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Identifiant::class, Fav::class],
    version = 1,
    exportSchema = false
)
abstract class TacDataBase : RoomDatabase() {
    abstract fun tacDao(): TacDao

    companion object {
        @Volatile
        private var instance: TacDataBase? = null



        fun getDatabase(context: Context): TacDataBase {

            Log.d(
                "JB",
                "getdatabase"
            )

            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    TacDataBase::class.java,
                    TAC_DATABASE
                )
                    // Cette ligne provoque la suppression et la recréation de la base de données en cas de migration
                    // .fallbackToDestructiveMigration()
                    // Cette ligne provoque (en théorie) le préremplissage de la BDD, mais KO pour le moment :-(
                    // .addCallback(BookDatabaseCallback())
                    .build()
            }
        }
    }
}
