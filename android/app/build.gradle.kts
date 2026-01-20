plugins {
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
    id("com.google.gms.google-services") // Pastikan ini ada di sini
}

android {
    namespace = "com.example.latihan"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        // Diperlukan untuk mendukung fitur Java 11 di Android lama
        isCoreLibraryDesugaringEnabled = true 
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    defaultConfig {
        applicationId = "com.example.latihan"
        minSdk = flutter.minSdkVersion // Minimal 21 disarankan untuk Firebase
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
        multiDexEnabled = true
    }
}

flutter {
    source = "../.."
}

dependencies {
    // TAMBAHKAN BARIS INI untuk memperbaiki error image_69f88f.png
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.3")
}
