package com.example.elements_layouts

import android.app.Application
import android.util.Log
import android.widget.Toast

class ApplicationClass : Application() {

    override fun onCreate() {
        super.onCreate()

        val appContext = applicationContext

        Log.d("MyApp", "Application started")
        Toast.makeText(appContext, "Application started", Toast.LENGTH_SHORT).show()
    }
}