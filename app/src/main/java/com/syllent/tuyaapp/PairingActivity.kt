package com.syllent.tuyaapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.material.button.MaterialButton
import com.tuya.smart.home.sdk.TuyaHomeSdk
import com.tuya.smart.home.sdk.bean.HomeBean
import com.tuya.smart.home.sdk.callback.ITuyaHomeResultCallback
import com.tuya.smart.sdk.api.IResultCallback
import com.tuya.smart.sdk.api.ITuyaActivator
import com.tuya.smart.sdk.api.ITuyaActivatorGetToken
import com.tuya.smart.sdk.bean.DeviceBean
import com.tuya.smart.sdk.enums.ActivatorModelEnum

class PairingActivity : AppCompatActivity() {

    private lateinit var btnStartPairing: MaterialButton
    private lateinit var statusText: TextView
    private lateinit var deviceInfoText: TextView
    private lateinit var progressBar: ProgressBar

    private var homeId: Long = 0L
    private var activator: ITuyaActivator? = null

    companion object {
        private const val REQUEST_PERMISSIONS = 200
        private val REQUIRED_PERMISSIONS = arrayOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.CHANGE_WIFI_STATE,
            Manifest.permission.ACCESS_WIFI_STATE
        )
        private val BLUETOOTH_PERMISSIONS = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            arrayOf(
                Manifest.permission.BLUETOOTH_SCAN,
                Manifest.permission.BLUETOOTH_CONNECT,
                Manifest.permission.BLUETOOTH_ADVERTISE
            )
        } else {
            arrayOf(
                Manifest.permission.BLUETOOTH,
                Manifest.permission.BLUETOOTH_ADMIN
            )
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pairing)

        // Configurar ActionBar
        supportActionBar?.title = getString(R.string.pairing_title)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        initViews()
        checkPermissions()
        getOrCreateHome()
    }

    private fun initViews() {
        btnStartPairing = findViewById(R.id.btnStartPairing)
        statusText = findViewById(R.id.statusText)
        deviceInfoText = findViewById(R.id.deviceInfoText)
        progressBar = findViewById(R.id.progressBar)

        btnStartPairing.setOnClickListener {
            startPairingProcess()
        }
    }

    private fun checkPermissions() {
        val allPermissions = REQUIRED_PERMISSIONS + BLUETOOTH_PERMISSIONS
        val permissionsToRequest = allPermissions.filter {
            ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED
        }

        if (permissionsToRequest.isNotEmpty()) {
            ActivityCompat.requestPermissions(
                this,
                permissionsToRequest.toTypedArray(),
                REQUEST_PERMISSIONS
            )
        }
    }

    private fun getOrCreateHome() {
        showLoading(true)
        statusText.text = "Verificando informações da casa..."

        TuyaHomeSdk.getHomeManagerInstance().queryHomeList(object : ITuyaHomeResultCallback {
            override fun onSuccess(homes: List<HomeBean>?) {
                runOnUiThread {
                    if (!homes.isNullOrEmpty()) {
                        homeId = homes[0].homeId
                        statusText.text = "Casa encontrada: ${homes[0].name}"
                        showLoading(false)
                    } else {
                        createNewHome()
                    }
                }
            }

            override fun onError(errorCode: String?, errorMsg: String?) {
                runOnUiThread {
                    statusText.text = "Erro ao buscar casa: $errorMsg"
                    createNewHome()
                }
            }
        })
    }

    private fun createNewHome() {
        statusText.text = "Criando nova casa..."

        TuyaHomeSdk.getHomeManagerInstance().createHome(
            "Minha Casa",
            0.0, // longitude
            0.0, // latitude
            "",
            listOf(),
            object : ITuyaHomeResultCallback {
                override fun onSuccess(home: HomeBean?) {
                    runOnUiThread {
                        home?.let {
                            homeId = it.homeId
                            statusText.text = "Casa criada: ${it.name}"
                            showLoading(false)
                        }
                    }
                }

                override fun onError(errorCode: String?, errorMsg: String?) {
                    runOnUiThread {
                        statusText.text = "Erro ao criar casa: $errorMsg"
                        showLoading(false)
                    }
                }
            }
        )
    }

    private fun startPairingProcess() {
        if (homeId == 0L) {
            Toast.makeText(this, "Erro: Casa não configurada", Toast.LENGTH_SHORT).show()
            return
        }

        showPairingModeDialog()
    }

    private fun showPairingModeDialog() {
        val options = arrayOf(
            "Modo WiFi (EZ Mode)",
            "Modo WiFi (AP Mode)",
            "Modo Bluetooth"
        )

        AlertDialog.Builder(this)
            .setTitle("Selecione o modo de pareamento")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> startWiFiEZMode()
                    1 -> startWiFiAPMode()
                    2 -> startBluetoothMode()
                }
            }
            .show()
    }

    private fun startWiFiEZMode() {
        showLoading(true)
        statusText.text = "Obtendo token de pareamento..."

        // Obter token de pareamento
        TuyaHomeSdk.getActivatorInstance().getActivatorToken(
            homeId,
            object : ITuyaActivatorGetToken {
                override fun onSuccess(token: String?) {
                    runOnUiThread {
                        token?.let {
                            statusText.text = "Token obtido. Iniciando pareamento WiFi EZ..."
                            performWiFiEZPairing(it)
                        }
                    }
                }

                override fun onFailure(errorCode: String?, errorMsg: String?) {
                    runOnUiThread {
                        showLoading(false)
                        statusText.text = "Erro ao obter token: $errorMsg"
                    }
                }
            }
        )
    }

    private fun performWiFiEZPairing(token: String) {
        // Exemplo de configuração WiFi
        // NOTA: Você precisará coletar essas informações do usuário
        val ssid = "YOUR_WIFI_SSID" // WiFi SSID
        val password = "YOUR_WIFI_PASSWORD" // WiFi Password

        val builder = com.tuya.smart.sdk.bean.ActivatorBuilder()
            .setSsid(ssid)
            .setContext(this)
            .setPassword(password)
            .setActivatorModel(ActivatorModelEnum.TY_EZ)
            .setTimeOut(120) // 120 segundos
            .setToken(token)
            .setListener(object : com.tuya.smart.sdk.api.ITuyaSmartActivatorListener {
                override fun onError(errorCode: String?, errorMsg: String?) {
                    runOnUiThread {
                        showLoading(false)
                        statusText.text = "Erro no pareamento: $errorMsg"
                        Toast.makeText(
                            this@PairingActivity,
                            "Erro: $errorMsg",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                override fun onActiveSuccess(device: DeviceBean?) {
                    runOnUiThread {
                        showLoading(false)
                        statusText.text = "Dispositivo pareado com sucesso!"
                        deviceInfoText.text = """
                            Nome: ${device?.name ?: "Desconhecido"}
                            ID: ${device?.devId ?: "N/A"}
                            Tipo: ${device?.productId ?: "N/A"}
                        """.trimIndent()

                        Toast.makeText(
                            this@PairingActivity,
                            "Dispositivo pareado: ${device?.name}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                override fun onStep(step: String?, data: Any?) {
                    runOnUiThread {
                        statusText.text = "Passo: $step"
                    }
                }
            })

        activator = TuyaHomeSdk.getActivatorInstance().newMultiActivator(builder)
        activator?.start()
    }

    private fun startWiFiAPMode() {
        Toast.makeText(this, "Modo AP WiFi - Em desenvolvimento", Toast.LENGTH_SHORT).show()
        statusText.text = "Modo AP WiFi será implementado"
    }

    private fun startBluetoothMode() {
        Toast.makeText(this, "Modo Bluetooth - Em desenvolvimento", Toast.LENGTH_SHORT).show()
        statusText.text = "Modo Bluetooth será implementado"
    }

    private fun showLoading(show: Boolean) {
        progressBar.visibility = if (show) View.VISIBLE else View.GONE
        btnStartPairing.isEnabled = !show
    }

    override fun onDestroy() {
        super.onDestroy()
        activator?.stop()
        activator?.onDestroy()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == REQUEST_PERMISSIONS) {
            val allGranted = grantResults.all { it == PackageManager.PERMISSION_GRANTED }
            if (!allGranted) {
                Toast.makeText(
                    this,
                    "Permissões necessárias não foram concedidas",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
