pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories { google(); mavenCentral() }
}
rootProject.name = "AdaptiveTeakUI"
include(":segment-compiler", ":adapter", ":theme-hyper", ":theme-color", ":teakui", ":catalog")

val miuixSource = file(
    System.getenv("MIUIX_SOURCE")
        ?: gradle.startParameter.projectProperties["miuixSource"]
        ?: file(".local/miuix-45645854cd46c32275c5666e3aafa9980d8f104e")
            .takeIf { it.resolve("settings.gradle.kts").isFile }?.path
        ?: "../miuix-src/miuix-45645854cd46c32275c5666e3aafa9980d8f104e",
)
if (miuixSource.resolve("settings.gradle.kts").isFile) {
    includeBuild(miuixSource) {
        dependencySubstitution {
            listOf(
                "miuix-core" to ":miuix-core",
                "miuix-shader" to ":miuix-shader",
                "miuix-squircle" to ":miuix-squircle",
                "miuix-ui" to ":miuix-ui",
                "miuix-blur" to ":miuix-blur",
                "miuix-preference" to ":miuix-preference",
                "miuix-icons" to ":miuix-icons",
                "miuix-glass" to ":miuix-glass",
                "miuix-glass-icons" to ":miuix-glass-icons",
                "miuix-nav" to ":miuix-nav",
            ).forEach { (artifact, projectPath) ->
                substitute(module("top.yukonga.miuix.kmp:$artifact"))
                    .using(project(projectPath))
                substitute(module("top.yukonga.miuix.kmp:${artifact}-android"))
                    .using(project(projectPath))
            }
        }
    }
}

