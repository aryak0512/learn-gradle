rootProject.name = "learn-gradle"

dependencyResolutionManagement{
    repositories.mavenCentral()
    repositories.google()
//    repositories.maven("http://your-repo.com"){
//        credentials.username = ""
//        credentials.password = ""
//    }

    //includeBuild("/any/other/project")
}

pluginManagement {
    repositories.gradlePluginPortal()

    // local plugins
    //includeBuild("/gradle/plugins")
}

include("app")
include("business-logic")
include("data-model")