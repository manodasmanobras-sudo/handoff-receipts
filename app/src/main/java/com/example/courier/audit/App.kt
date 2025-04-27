package com.example.courier.audit

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("handoff-receipts", "engine ready=$ok ($message)") }
    }
}
