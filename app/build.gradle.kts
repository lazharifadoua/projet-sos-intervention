plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.sosintervention"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.sosintervention"
        // a9al version ta9belha l'application : Android 10 (API 29), kima fel cours
        minSdk = 29
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.1")
}
