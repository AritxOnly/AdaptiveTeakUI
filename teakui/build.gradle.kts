plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeCompiler)
}

android {
    namespace = "com.aritxonly.teakui"
    compileSdk { version = release(37) { minorApiLevel = 2 } }
    buildToolsVersion = "37.0.0"

    defaultConfig {
        minSdk = 33
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
    }
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    testImplementation("junit:junit:4.13.2")
    api(project(":adapter"))
    api(project(":components"))
    implementation(libs.coui.ui)
    implementation(libs.coui.preference)
    implementation(libs.coui.blur)
    implementation(project(":theme-hyper"))
    implementation(project(":theme-color"))
    implementation(project(":theme-origin"))
}
