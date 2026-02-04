package com.example.myreciclerview

import android.content.Context

class Prefs(val context: Context) {
    val SHARED_NAME = "Mydtb"
    val SHARED_JOJO_NAME = "name"
    val SHARED_REAL_NAME = "lastname"
    val SHARED_PUBLISHER = "option"

    val storage = context.getSharedPreferences(SHARED_NAME,0)

    fun saveName(name: String){
        storage.edit().putString(SHARED_JOJO_NAME,name).apply()
    }
    fun saveLastname(lastname: String){
        storage.edit().putString(SHARED_REAL_NAME,lastname).apply()
    }

    fun saveFormal(option: String){
        storage.edit().putString(SHARED_PUBLISHER,option).apply()
    }

    fun getName(): String{
        return storage.getString(SHARED_JOJO_NAME,"")!!
    }
    fun getLastname(): String{
        return storage.getString(SHARED_REAL_NAME,"")!!
    }
    fun getFormal(): String{
        return storage.getString(SHARED_PUBLISHER,"")!!
    }

    fun wipe(){
        storage.edit().clear().apply()
    }
}