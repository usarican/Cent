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

rootProject.name = "Cent"
include(":app")
include(":feature")
include(":core:network")
include(":core:navigation")
include(":feature:markets:api")
include(":feature:markets:impl")
include(":feature:trending:api")
include(":feature:trending:impl")
include(":feature:watchlist:api")
include(":feature:watchlist:impl")
include(":feature:settings:api")
include(":feature:settings:impl")
