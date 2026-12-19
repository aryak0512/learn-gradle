// this is "my-java-base" convention plugin

plugins {
    id("java")
    id("com.diffplug.spotless")
}
java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}