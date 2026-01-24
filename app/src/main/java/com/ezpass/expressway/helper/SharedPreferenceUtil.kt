package com.ezpass.expressway.helper

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatActivity
import com.ezpass.expressway.MyApplication
import com.ezpass.expressway.api.model.UserModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.Locale

class SharedPreferenceUtil {

    private var context = MyApplication.context

    fun addToSp(
        key: String,
        data: String,
        mode: Int = AppCompatActivity.MODE_PRIVATE
    ) {
        try {
            val sharedPreferences = context.getSharedPreferences(key, mode)

            val myEdit = sharedPreferences.edit()
            myEdit.putString(key, data)
            myEdit.commit()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun removeFromSp(
        key: String
    ) {
        try {
            val sharedPreferences = context.getSharedPreferences(key, AppCompatActivity.MODE_PRIVATE)

            val myEdit = sharedPreferences.edit()
            myEdit.remove(key)
            myEdit.commit()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getFromSp(
        key: String,
        mode: Int = AppCompatActivity.MODE_PRIVATE
    ): String? {
        return try {
            val sharedPreferences = context.getSharedPreferences(key, mode)
            val string = sharedPreferences.getString(key, null)?.replace("\"\"", "\"")
            return string
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun getSupportedCountries(): String {
        val sharedPrefs = context.getSharedPreferences("AppConfig", Context.MODE_PRIVATE)
        return sharedPrefs.getString("supportedCountriesStr", null).toString()
    }


    fun getStringSharePreference(context: Context, key: String) : String{
        val pref = context.getSharedPreferences(key, Context.MODE_PRIVATE)
        return pref.getString(key, "") ?: ""
    }

    fun setStringSharePreference(context: Context, key : String, value: String){
        val pref = context.getSharedPreferences(key, Context.MODE_PRIVATE)
        val editor = pref.edit()
        editor.putString(key, value)
        editor.apply()
    }
    fun changeLanguage(context: Activity, language: String) {
        val locale = Locale(language)
        Locale.setDefault(locale)
        setStringSharePreference(context, Constants.ApiKey.LANGUAGE, language)
        val res = context.resources
        val config = Configuration(res.configuration)
        config.locale = locale
        res.updateConfiguration(config, res.displayMetrics)
    }


    fun saveUserSharePreference(context: Context, user: UserModel){
        val userJson = Gson().toJson(user)
        setStringSharePreference(context, Constants.SharedPreferenceKey.USER_KEY, userJson)
    }

    fun getUserSharePreference(context: Context): UserModel{
        val userJson = getStringSharePreference(context, Constants.SharedPreferenceKey.USER_KEY)
        return if(userJson!= ""){
            val typeToken = object : TypeToken<UserModel>(){}.type
            val gson = Gson()
            gson.fromJson(userJson, typeToken)
        }else{
            UserModel()
        }
    }

    fun clearSessionUser(context: Context){
        setStringSharePreference(context, Constants.SharedPreferenceKey.USER_KEY, "")
    }

}