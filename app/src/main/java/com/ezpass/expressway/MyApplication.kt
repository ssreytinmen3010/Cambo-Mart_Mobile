package com.ezpass.expressway

import androidx.appcompat.app.AppCompatDelegate
import androidx.multidex.MultiDexApplication

class MyApplication: MultiDexApplication() {

    companion object {
        lateinit var context: MyApplication
    }

    override fun onCreate() {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        super.onCreate()
        context = this
    }
}