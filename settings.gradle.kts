// ===========================================================================
//  مخابز وحلويات العامر — AMAR
//  settings.gradle.kts
//  الحزمة: AMAR-PACKAGE-01  |  الإصدار: v1.0.0-shell
// ===========================================================================
pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "AMAR-Android"
include(":app")
