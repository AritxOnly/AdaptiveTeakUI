plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeCompiler)
}

android {
    namespace = "com.aritxonly.teakui.catalog"
    compileSdk { version = release(37) { minorApiLevel = 2 } }
    buildToolsVersion = "37.0.0"

    defaultConfig {
        applicationId = "com.aritxonly.teakui.catalog"
        versionCode = 1
        versionName = "0.1.0"
        targetSdk = 37
        minSdk = 33
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    // Android 测试复用宿主 APK 的运行时依赖，和 Espresso 的 concurrent-futures 版本对齐。
    constraints { debugImplementation("androidx.concurrent:concurrent-futures:1.2.0") }
    add("kotlinCompilerPluginClasspath", project(":segment-compiler"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4:1.12.1")
    androidTestImplementation(libs.coui.ui)
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
    androidTestImplementation("androidx.test:runner:1.7.0")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    implementation(libs.miuix.icons)
    implementation(project(":teakui"))
    implementation(libs.androidx.activity.compose)
}
