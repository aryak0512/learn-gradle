// this is "my-java-base" plugin

plugins {
    id("java")
}
java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}