package com.example.event.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("resold-ticket-check", "engine ready=$ok ($message)") }
    }
}
