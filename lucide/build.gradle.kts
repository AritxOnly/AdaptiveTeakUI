plugins {
    alias(libs.plugins.androidLibrary)
}

android {
    namespace = "com.aritxonly.teakui.lucide"
    compileSdk { version = release(37) { minorApiLevel = 2 } }
    buildToolsVersion = "37.0.0"
    defaultConfig { minSdk = 33 }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

kotlin { jvmToolchain(21) }

dependencies {
    api(libs.compose.ui)
    testImplementation("junit:junit:4.13.2")
}
