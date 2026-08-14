plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.dcom.testproject"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.dcom.testproject"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        compose = true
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
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)

    // Compose BOM - Manages compatible versions for all Compose libraries.
    implementation(platform(libs.androidx.compose.bom))

// Integrates Jetpack Compose with Android Activity.
    implementation(libs.androidx.activity.compose)

// Core Compose UI toolkit.
    implementation(libs.androidx.ui)

// Graphics APIs for drawing, colors, shapes, etc.
    implementation(libs.androidx.ui.graphics)

// Enables @Preview support in Android Studio.
    implementation(libs.androidx.ui.tooling.preview)

// Material Design 3 components like Button, Card, Scaffold, TopAppBar, etc.
    implementation(libs.androidx.material3)

// Android KTX extensions and lifecycle-aware coroutine support.
    implementation(libs.androidx.lifecycle.runtime.ktx)

// Lifecycle-aware APIs for Compose (e.g., collectAsStateWithLifecycle()).
    implementation(libs.androidx.lifecycle.runtime.compose)

// Provides ViewModel integration in Compose (viewModel(), hiltViewModel()).
    implementation(libs.androidx.lifecycle.viewmodel.compose)

// Android Studio inspection and interactive previews (Debug only).
    debugImplementation(libs.androidx.ui.tooling)

// Required for Compose UI testing (Debug only).
    debugImplementation(libs.androidx.ui.test.manifest)

    // Kotlin Coroutines

// Core Coroutine APIs (launch, async, Flow, etc.)
    implementation(libs.kotlinx.coroutines.core)

// Android-specific Coroutine support (Dispatchers.Main)
    implementation(libs.kotlinx.coroutines.android)

// Coroutine testing utilities
    testImplementation(libs.kotlinx.coroutines.test)

    // =========================
// Hilt Dependency Injection
// =========================

// Core Hilt library
    implementation(libs.hilt.android)

// Enables hiltViewModel() in Jetpack Compose
    implementation(libs.hilt.navigation.compose)

// Generates Hilt dependency graph at compile time
    ksp(libs.hilt.compiler)

    // =========================
// Retrofit & Networking
// =========================

// Type-safe HTTP client
    implementation(libs.retrofit)

// JSON Converter (Gson)
    implementation(libs.retrofit.converter.gson)

// HTTP Client
    implementation(libs.okhttp)

// Logs API requests & responses
    implementation(libs.okhttp.logging.interceptor)

    // =========================
// Unit Testing
// =========================

// JUnit testing framework
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    // Mockito mocking framework
    testImplementation(libs.mockito.core)

// Kotlin extensions for Mockito
    testImplementation(libs.mockito.kotlin)

// Coroutines testing utilities
    testImplementation(libs.kotlinx.coroutines.test)
}