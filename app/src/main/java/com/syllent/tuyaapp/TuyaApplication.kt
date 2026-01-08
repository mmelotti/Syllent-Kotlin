package com.syllent.tuyaapp

import android.app.Application
import com.tuya.smart.home.sdk.TuyaHomeSdk

class TuyaApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Inicializar o SDK da Tuya
        TuyaHomeSdk.init(
            this,
            "puctaw54epemuetxm4j5",                    // App Key
            "ghfuvprrq5f39rwwcr4jhetgqgsxuusg",        // App Secret
            ""
        )

        // Configurar log para debug (opcional)
        TuyaHomeSdk.setDebugMode(BuildConfig.DEBUG)
    }
}
