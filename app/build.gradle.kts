plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

// CI passes -PversionCode=<run number> so every published build can install over the last one.
val buildNumber = (project.findProperty("versionCode") as String?)?.toIntOrNull() ?: 1

// The APK on GitHub (-Psideload=true) keeps the app's first ID, so it still updates the copies people already have.
// Google Play gets an ID of its own, which can never change once it is uploaded.
val sideload = project.findProperty("sideload") == "true"

android {
    namespace = "io.github.aviouslyy.lifetracker"
    compileSdk { version = release(37) { minorApiLevel = 1 } }

    defaultConfig {
        applicationId = if (sideload) "io.github.aviouslyy.lifetracker" else "io.github.aviouslyy.onyx"
        minSdk = 26
        targetSdk = 36
        versionCode = buildNumber
        versionName = "1.0.$buildNumber"
    }

    signingConfigs {
        create("release") {
            storeFile = file("release.keystore")
            storePassword = System.getenv("SIGNING_STORE_PASSWORD") ?: "lifetracker"
            keyAlias = System.getenv("SIGNING_KEY_ALIAS") ?: "lifetracker"
            keyPassword = System.getenv("SIGNING_KEY_PASSWORD") ?: "lifetracker"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(project(":shared"))
    implementation("androidx.activity:activity-compose:1.12.4")
    implementation("androidx.core:core-ktx:1.18.0")
    implementation("org.jetbrains.compose.runtime:runtime:1.13.0")
}
