import androidx.glance.appwidget.compose

plugins {
    alias(libs.plugins.android.application) // Or id("com.android.application")
    alias(libs.plugins.kotlin.android)      // Or id("org.jetbrains.kotlin.android")
    alias(libs.plugins.jetbrains.compose)
    // If you use Kotlin Kapt or KSP for annotation processing, add those plugins here
}

android {
    namespace = "com.yourdomain.tractorrentalapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.yourdomain.tractorrentalapp"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.10" // Ensure this is compatible with your Kotlin and Compose versions
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
        // ... other dependencies
    implementation("androidx.glance:glance:1.2.0-alpha01")
    implementation("androidx.glance:glance-appwidget:1.2.0-alpha01")
        // If you are using Glance for Wear OS Tiles, also add:
        // implementation("androidx.glance:glance-wear-tiles:1.0.0-alpha05")



    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat) // If you're using AppCompat
    implementation(libs.material)          // For Material Design components (non-Compose)

    // Navigation for Compose
    implementation(libs.androidx.navigation.compose)

    // Jetpack Compose BoM and specific dependencies
    implementation(platform("androidx.compose:compose-bom:2024.02.02"))
    implementation("androidx.activity:activity-compose:1.8.2") // Ensure latest stable
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3") // Or libs.androidx.material3.android if defined

    // Testing dependencies (examples)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.02.02"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
