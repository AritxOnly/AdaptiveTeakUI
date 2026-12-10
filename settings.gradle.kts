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
include(":lucide", ":segment-compiler", ":adapter", ":components", ":theme-hyper", ":theme-color", ":theme-origin", ":teakui", ":catalog")

val miuixSource = file(
    System.getenv("MIUIX_SOURCE")
        ?: gradle.startParameter.projectProperties["miuixSource"]
        ?: file(".local/miuix-bc1024d78a154f5167efff262ae5ed66264c481e")
            .path,
)
check(miuixSource.resolve("settings.gradle.kts").isFile) {
    "Run python3 tools/setup-miuix.py before building"
}
run {
    includeBuild(miuixSource) {
        dependencySubstitution {
            listOf(
                "miuix-core" to ":miuix-core",
                "miuix-material" to ":miuix-material",
                "miuix-squircle" to ":miuix-squircle",
                "miuix-ui" to ":miuix-ui",
                "miuix-blur" to ":miuix-blur",
                "miuix-preference" to ":miuix-preference",
                "miuix-icons" to ":miuix-icons",
                "miuix-glass" to ":miuix-glass",
                "miuix-glass-icons" to ":miuix-glass-icons",
                "miuix-nav" to ":miuix-nav",
                "miuix-window" to ":miuix-window",
            ).forEach { (artifact, projectPath) ->
                substitute(module("top.yukonga.miuix.kmp:$artifact"))
                    .using(project(projectPath))
                substitute(module("top.yukonga.miuix.kmp:${artifact}-android"))
                    .using(project(projectPath))
            }
        }
    }
}

