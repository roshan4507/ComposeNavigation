package com.vicks.compnav

import android.app.Application
import com.vicks.compnav.data.AppRepository

class MyApp: Application() {

    private lateinit var repository: AppRepository

    override fun onCreate() {
        super.onCreate()
        repository = AppRepository()
    }

    fun getRepository(): AppRepository{
        return repository
    }
}