plugins {
    alias(libs.plugins.kotlinJvm)
}

group = "com.aritxonly.teakui"

kotlin {
    jvmToolchain(21)
}

dependencies {
    val compiler = "org.jetbrains.kotlin:kotlin-compiler-embeddable:${libs.versions.kotlin.get()}"
    compileOnly(compiler)
    testImplementation(compiler)
    testImplementation("junit:junit:4.13.2")
}

tasks.test {
    val pluginJar = tasks.jar.flatMap { it.archiveFile }
    val api = rootProject.file("adapter/src/main/kotlin/com/aritxonly/teakui/SegmentMaxDisplay.kt")
    inputs.files(pluginJar, api)
    systemProperty("teak.segment.plugin", pluginJar.get().asFile.absolutePath)
    systemProperty("teak.segment.api", api.absolutePath)
}
