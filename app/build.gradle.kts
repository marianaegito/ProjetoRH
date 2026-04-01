plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "br.com.fiap"
    compileSdk = 34

    defaultConfig {
        applicationId = "br.com.fiap"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.3"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {

    // ================= CORE =================
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.activity:activity-compose:1.8.2")

    // ================= LIFECYCLE =================
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2")

    // 🔥 ESSENCIAL para StateFlow (resolve collectAsState)
    implementation("androidx.compose.runtime:runtime:1.5.3")

    // ================= COMPOSE UI =================
    implementation("androidx.compose.ui:ui:1.5.3")
    implementation("androidx.compose.ui:ui-tooling-preview:1.5.3")

    // ================= MATERIAL 3 =================
    implementation("androidx.compose.material3:material3:1.1.2")

    // 🔥 MATERIAL (necessário para alguns ícones)
    implementation("androidx.compose.material:material:1.5.3")

    // 🔥 ÍCONES (resolve Home, Sync, BarChart, etc.)
    implementation("androidx.compose.material:material-icons-extended:1.5.3")

    // ================= DEBUG =================
    debugImplementation("androidx.compose.ui:ui-tooling:1.5.3")
}