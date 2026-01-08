package com.syllent.tuyaapp

import android.app.Application
import com.tuya.smart.home.sdk.TuyaHomeSdk

class TuyaApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Inicializar o SDK da Tuya
        // IMPORTANTE: Substitua APP_KEY e APP_SECRET pelas suas credenciais da Tuya
        // Você pode obter essas credenciais no console da Tuya IoT Platform
        TuyaHomeSdk.init(
            this,
            "YOUR_APP_KEY",      // Substitua pela sua App Key
            "YOUR_APP_SECRET",   // Substitua pela sua App Secret
            ""
        )

        // Configurar log para debug (opcional)
        TuyaHomeSdk.setDebugMode(BuildConfig.DEBUG)
    }
}
