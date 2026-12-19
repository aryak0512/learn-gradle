rootProject.name = "learn-gradle"

// places to pull dependencies from
dependencyResolutionManagement {
    repositories.gradlePluginPortal() // important!
}

include("java-plugins")