plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.mangaversenative"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.mangaversenative"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.constraintlayout)
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // --- NOSSAS FERRAMENTAS NOVAS ---
    // 1. RETROFIT (Conexão com API)
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    // 2. OKHTTP (Para o Timeout de 60 segundos funcionar)
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    // 3. GLIDE (Para carregar imagens depois)
    implementation("com.github.bumptech.glide:glide:4.16.0")
}