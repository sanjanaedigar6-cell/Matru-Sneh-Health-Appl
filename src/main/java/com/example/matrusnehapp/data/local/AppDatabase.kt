package com.example.matrusnehapp.data.local

import android.content.Context
import com.example.matrusnehapp.data.local.dao.HealthDao
import com.example.matrusnehapp.utils.Constants

class AppDatabase private constructor(context: Context) {
    val healthDao: HealthDao = HealthDao(
        context.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE)
    )

    companion object {
        @Volatile private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                instance ?: AppDatabase(context.applicationContext).also { instance = it }
            }
        }
    }
}
