pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://acyka.dev/packages/maven") {
            content { includeGroup("cc.acyka") }
        }
    }
}

rootProject.name = "acyka-android-login"
include(":app")
