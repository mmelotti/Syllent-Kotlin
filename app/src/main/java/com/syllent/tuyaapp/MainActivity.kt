package com.syllent.tuyaapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.thingclips.smart.home.sdk.ThingHomeSdk

class MainActivity : AppCompatActivity() {

    private lateinit var btnLogin: MaterialButton
    private lateinit var btnPairing: MaterialButton
    private lateinit var statusText: TextView

    companion object {
        const val REQUEST_LOGIN = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupListeners()
        checkLoginStatus()
    }

    private fun initViews() {
        btnLogin = findViewById(R.id.btnLogin)
        btnPairing = findViewById(R.id.btnPairing)
        statusText = findViewById(R.id.statusText)
    }

    private fun setupListeners() {
        // Botão de Login
        btnLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivityForResult(intent, REQUEST_LOGIN)
        }

        // Botão de Pareamento
        btnPairing.setOnClickListener {
            // Verifica se o usuário está logado antes de permitir pareamento
            if (isUserLoggedIn()) {
                val intent = Intent(this, PairingActivity::class.java)
                startActivity(intent)
            } else {
                statusText.text = "Por favor, faça login primeiro"
            }
        }
    }

    private fun checkLoginStatus() {
        if (isUserLoggedIn()) {
            val user = ThingHomeSdk.getUserInstance()?.user
            statusText.text = "Usuário logado: ${user?.username ?: "Desconhecido"}"
            btnLogin.text = "Logout"
        } else {
            statusText.text = "Nenhum usuário logado"
            btnLogin.text = getString(R.string.btn_login)
        }
    }

    private fun isUserLoggedIn(): Boolean {
        return ThingHomeSdk.getUserInstance()?.user != null
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == REQUEST_LOGIN && resultCode == RESULT_OK) {
            checkLoginStatus()
        }
    }

    override fun onResume() {
        super.onResume()
        checkLoginStatus()
    }
}
