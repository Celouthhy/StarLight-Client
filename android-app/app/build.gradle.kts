plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "io.github.celouthhy.starlight"
    compileSdk = 35
    defaultConfig {
        applicationId = "io.github.celouthhy.starlight"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }

    signingConfigs {
        create("preview") {
            storeFile = file("starlight-preview.keystore")
            storePassword = "starlight-preview"
            keyAlias = "starlight-preview"
            keyPassword = "starlight-preview"
        }
    }

    buildTypes {
        getByName("debug") {
            signingConfig = signingConfigs.getByName("preview")
        }
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    testImplementation("junit:junit:4.13.2")
}
