plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

android {
    namespace = "de.hamlookup.rufzeichen"
    compileSdk = 36

    defaultConfig {
        applicationId = "de.hamlookup.rufzeichen"
        minSdk = 24
        targetSdk = 36
        versionCode = 36
        versionName = "1.18.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables { useSupportLibrary = true }
    }

    // Fixed signing key so every build (incl. CI) produces an APK that can be
    // installed as an update over previous versions. This is a throwaway app
    // signing key committed on purpose (not a production release secret).
    signingConfigs {
        create("stable") {
            storeFile = file("rufzeichen.keystore")
            storePassword = "rufzeichen"
            keyAlias = "rufzeichen"
            keyPassword = "rufzeichen"
        }
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("stable")
        }
        release {
            // R8: shrinks and obfuscates the release build (Play "DEX optimisation").
            // The mapping file is bundled into the AAB and uploaded to Play automatically.
            isMinifyEnabled = true
            isShrinkResources = true
            // Native debug symbols for the bundled .so files (Play Console warning).
            ndk { debugSymbolLevel = "FULL" }
            signingConfig = signingConfigs.getByName("stable")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.activity.compose)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.navigation.compose)

    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)

    implementation(libs.androidx.datastore.preferences)
    implementation(libs.okhttp)
    implementation(libs.jsoup)
    implementation(libs.osmdroid.android)
    implementation(libs.androidx.browser)
    implementation(libs.kotlinx.coroutines.android)

    debugImplementation(libs.androidx.ui.tooling)
}

// AGP 9: Kotlin is built in; compiler options moved from android.kotlinOptions.
kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}
