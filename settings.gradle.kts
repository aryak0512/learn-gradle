rootProject.name = "learn-gradle"

// places to pull dependencies from
dependencyResolutionManagement {
    repositories.mavenCentral()
    repositories.google()
//    repositories.maven("http://your-repo.com"){
//        credentials.username = ""
//        credentials.password = ""
//    }

    //includeBuild("/any/other/project")
}

// places to pull plugins from
pluginManagement {
    repositories.gradlePluginPortal()
    repositories.google()
    // local plugins
    //includeBuild("/gradle/plugins")
}

// modules in this project
include("app")
include("business-logic")
include("data-model")