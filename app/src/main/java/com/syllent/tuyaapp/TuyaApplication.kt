package com.syllent.tuyaapp

import android.app.Application
import android.util.Log

import com.thingclips.smart.home.sdk.ThingHomeSdk

class TuyaApplication : Application() {


companion object {
        private const val TAG = "TuyaAppDebug"
        private const val APP_KEY = "YOUR_APP_KEY"
        private const val APP_SECRET = "YOUR_APP_SECRET"
    }


    override fun onCreate() {
        super.onCreate()


Log.d(TAG, "Application onCreate called")

        // Step 1: Force load native libraries manually
        try {
            Log.d(TAG, "Loading native library: thing_security")
            System.loadLibrary("thing_security")
            Log.d(TAG, "Loaded thing_security successfully")

            Log.d(TAG, "Loading native library: thingmmkv")
            System.loadLibrary("thingmmkv")
            Log.d(TAG, "Loaded thingmmkv successfully")
        } catch (e: UnsatisfiedLinkError) {
            Log.e(TAG, "Failed to load native library", e)
        }


        
        // Inicializar o SDK da Tuya
        ThingHomeSdk.init(
            this,
            "puctaw54epemuetxm4j5",                    // App Key
            "ghfuvprrq5f39rwwcr4jhetgqgsxuusg",        // App Secret
        )

        // Configurar log para debug (opcional)
        ThingHomeSdk.setDebugMode(true)
    }
}
