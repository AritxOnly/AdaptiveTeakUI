plugins {
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeCompiler)
}

android {
    namespace = "com.aritxonly.teakui.origin"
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
    implementation(libs.miuix.glass)
    implementation(libs.alg.backdrop)
    implementation(libs.kyant.shapes)
    implementation(project(":adapter"))
    implementation(project(":components"))
    // 首期未定制的表单和弹层复用已有实现。
    implementation(project(":theme-hyper"))
    testImplementation("junit:junit:4.13.2")
}
