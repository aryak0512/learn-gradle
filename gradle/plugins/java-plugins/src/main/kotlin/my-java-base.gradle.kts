// this is "my-java-base" convention plugin

plugins {
    id("java")
}
java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}