package com.syllent.tuyaapp

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.tuya.smart.android.user.api.ILoginCallback
import com.tuya.smart.home.sdk.TuyaHomeSdk
import com.tuya.smart.sdk.api.IResultCallback

class LoginActivity : AppCompatActivity() {

    private lateinit var emailInput: TextInputEditText
    private lateinit var passwordInput: TextInputEditText
    private lateinit var btnSignIn: MaterialButton
    private lateinit var progressBar: ProgressBar
    private lateinit var errorText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Configurar ActionBar
        supportActionBar?.title = getString(R.string.login_title)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        initViews()
        setupListeners()
    }

    private fun initViews() {
        emailInput = findViewById(R.id.emailInput)
        passwordInput = findViewById(R.id.passwordInput)
        btnSignIn = findViewById(R.id.btnSignIn)
        progressBar = findViewById(R.id.progressBar)
        errorText = findViewById(R.id.errorText)
    }

    private fun setupListeners() {
        btnSignIn.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (validateInputs(email, password)) {
                performLogin(email, password)
            }
        }
    }

    private fun validateInputs(email: String, password: String): Boolean {
        errorText.text = ""

        if (email.isEmpty()) {
            errorText.text = "Por favor, insira seu email ou telefone"
            return false
        }

        if (password.isEmpty()) {
            errorText.text = "Por favor, insira sua senha"
            return false
        }

        if (password.length < 6) {
            errorText.text = "A senha deve ter pelo menos 6 caracteres"
            return false
        }

        return true
    }

    private fun performLogin(emailOrPhone: String, password: String) {
        showLoading(true)
        errorText.text = ""

        // Determinar se é email ou telefone
        val countryCode = "55" // Código do Brasil, ajuste conforme necessário

        if (isEmail(emailOrPhone)) {
            // Login com email
            loginWithEmail(countryCode, emailOrPhone, password)
        } else {
            // Login com telefone
            loginWithPhone(countryCode, emailOrPhone, password)
        }
    }

    private fun loginWithEmail(countryCode: String, email: String, password: String) {
        TuyaHomeSdk.getUserInstance().loginWithEmail(
            countryCode,
            email,
            password,
            object : ILoginCallback {
                override fun onSuccess(user: com.tuya.smart.sdk.bean.User?) {
                    runOnUiThread {
                        showLoading(false)
                        Toast.makeText(
                            this@LoginActivity,
                            getString(R.string.login_success),
                            Toast.LENGTH_LONG
                        ).show()

                        // Retorna para a MainActivity
                        setResult(RESULT_OK)
                        finish()
                    }
                }

                override fun onError(code: String?, error: String?) {
                    runOnUiThread {
                        showLoading(false)
                        errorText.text = "Erro: ${error ?: "Falha ao fazer login"}"
                        Toast.makeText(
                            this@LoginActivity,
                            getString(R.string.login_error),
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        )
    }

    private fun loginWithPhone(countryCode: String, phone: String, password: String) {
        TuyaHomeSdk.getUserInstance().loginWithPhonePassword(
            countryCode,
            phone,
            password,
            object : ILoginCallback {
                override fun onSuccess(user: com.tuya.smart.sdk.bean.User?) {
                    runOnUiThread {
                        showLoading(false)
                        Toast.makeText(
                            this@LoginActivity,
                            getString(R.string.login_success),
                            Toast.LENGTH_LONG
                        ).show()

                        // Retorna para a MainActivity
                        setResult(RESULT_OK)
                        finish()
                    }
                }

                override fun onError(code: String?, error: String?) {
                    runOnUiThread {
                        showLoading(false)
                        errorText.text = "Erro: ${error ?: "Falha ao fazer login"}"
                        Toast.makeText(
                            this@LoginActivity,
                            getString(R.string.login_error),
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        )
    }

    private fun isEmail(input: String): Boolean {
        return input.contains("@")
    }

    private fun showLoading(show: Boolean) {
        progressBar.visibility = if (show) View.VISIBLE else View.GONE
        btnSignIn.isEnabled = !show
        emailInput.isEnabled = !show
        passwordInput.isEnabled = !show
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
