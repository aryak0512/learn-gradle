plugins {
    id("my-application")
}

application {
    mainClass.set("com.aryak.Runner")
}

dependencies {
    implementation(project(":business-logic"))
    implementation(project(":data-model"))
}