# Syllent Tuya App

Aplicativo Android desenvolvido em Kotlin para integração com a plataforma IoT da Tuya, permitindo login de usuários e pareamento de dispositivos BizBundle.

## 📱 Funcionalidades

- **Tela Principal**: Interface com dois botões principais
  - Botão de Login Tuya
  - Botão de Pareamento BizBundle

- **Tela de Login**:
  - Login com email ou telefone
  - Validação integrada com SDK da Tuya
  - Retorno automático para tela principal após login bem-sucedido

- **Tela de Pareamento**:
  - Pareamento de dispositivos BizBundle
  - Suporte a múltiplos modos de pareamento:
    - WiFi EZ Mode
    - WiFi AP Mode (em desenvolvimento)
    - Bluetooth Mode (em desenvolvimento)

## 🔧 Configuração

### Pré-requisitos

1. Android Studio Arctic Fox ou superior
2. JDK 8 ou superior
3. Conta de desenvolvedor na plataforma Tuya IoT

### Credenciais da Tuya

Antes de compilar o projeto, você precisa configurar suas credenciais da Tuya:

1. Acesse [Tuya IoT Platform](https://iot.tuya.com/)
2. Crie um novo projeto ou use um existente
3. Obtenha as credenciais:
   - **App Key** (Access ID)
   - **App Secret** (Access Secret)

4. Edite o arquivo `TuyaApplication.kt` e substitua as credenciais:

```kotlin
TuyaHomeSdk.init(
    this,
    "YOUR_APP_KEY",      // Substitua pela sua App Key
    "YOUR_APP_SECRET",   // Substitua pela sua App Secret
    ""
)
```

### Configuração WiFi para Pareamento

No arquivo `PairingActivity.kt`, configure as credenciais WiFi:

```kotlin
val ssid = "YOUR_WIFI_SSID"       // Nome da rede WiFi
val password = "YOUR_WIFI_PASSWORD" // Senha da rede WiFi
```

## 🚀 Como Executar

1. Clone o repositório:
```bash
git clone https://github.com/seu-usuario/Syllent-Kotlin.git
cd Syllent-Kotlin
```

2. Abra o projeto no Android Studio

3. Configure suas credenciais da Tuya (veja seção acima)

4. Sincronize o projeto com o Gradle

5. Conecte um dispositivo Android ou inicie um emulador

6. Execute o aplicativo (Run > Run 'app')

## 📋 Permissões Necessárias

O aplicativo requer as seguintes permissões:

- `INTERNET` - Comunicação com API da Tuya
- `ACCESS_NETWORK_STATE` - Verificar estado da rede
- `ACCESS_WIFI_STATE` - Acessar informações WiFi
- `CHANGE_WIFI_STATE` - Modificar configurações WiFi
- `ACCESS_FINE_LOCATION` - Localização para pareamento
- `ACCESS_COARSE_LOCATION` - Localização aproximada
- `BLUETOOTH` - Pareamento Bluetooth
- `BLUETOOTH_ADMIN` - Administração Bluetooth
- `BLUETOOTH_SCAN` - Escanear dispositivos Bluetooth (Android 12+)
- `BLUETOOTH_CONNECT` - Conectar dispositivos Bluetooth (Android 12+)

## 📦 Dependências Principais

```kotlin
// Tuya Smart Home SDK
implementation("com.tuya.smart:tuyasmart:5.6.0")
implementation("com.tuya.smart:tuyasmart-bizbundle-activate:5.6.0")

// Material Design
implementation("com.google.android.material:material:1.11.0")

// Coroutines
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
```

## 📱 Estrutura do Projeto

```
app/
├── src/main/
│   ├── java/com/syllent/tuyaapp/
│   │   ├── TuyaApplication.kt      # Inicialização do SDK
│   │   ├── MainActivity.kt          # Tela principal
│   │   ├── LoginActivity.kt         # Tela de login
│   │   └── PairingActivity.kt       # Tela de pareamento
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_main.xml
│   │   │   ├── activity_login.xml
│   │   │   └── activity_pairing.xml
│   │   └── values/
│   │       ├── strings.xml
│   │       ├── colors.xml
│   │       └── themes.xml
│   └── AndroidManifest.xml
└── build.gradle.kts
```

## 🔐 Segurança

**IMPORTANTE**: Nunca faça commit das suas credenciais da Tuya no repositório. Considere usar:

- Variáveis de ambiente
- Arquivos de propriedades locais (não versionados)
- Secrets do GitHub (para CI/CD)

## 📖 Documentação Adicional

- [Tuya IoT Platform](https://developer.tuya.com/)
- [Tuya Android SDK Documentation](https://developer.tuya.com/en/docs/app-development/android-app-sdk/preparation)
- [BizBundle Documentation](https://developer.tuya.com/en/docs/iot/device-pairing)

## 🤝 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para abrir issues e pull requests.

## 📄 Licença

Este projeto é desenvolvido para fins educacionais e de demonstração.

## ✨ Próximos Passos

- [ ] Implementar modo AP WiFi completo
- [ ] Implementar modo Bluetooth completo
- [ ] Adicionar gerenciamento de dispositivos
- [ ] Implementar controle de dispositivos
- [ ] Adicionar suporte a múltiplas casas
- [ ] Implementar logout
- [ ] Adicionar testes unitários
- [ ] Melhorar tratamento de erros

## 📞 Suporte

Para questões relacionadas ao SDK da Tuya, consulte a [documentação oficial](https://developer.tuya.com/) ou o [fórum de desenvolvedores](https://www.tuyaos.com/).

---

Desenvolvido com ❤️ usando Kotlin e Tuya SDK
