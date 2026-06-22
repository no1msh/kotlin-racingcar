plugins {
    kotlin("jvm") version "2.1.0"
    id("org.jlleitschuh.gradle.ktlint") version "12.1.2"
    application
}

group = "camp.nextstep.edu"
version = "1.0-SNAPSHOT"

application {
    mainClass.set("MainKt")
}

kotlin {
    jvmToolchain(21)
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter", "junit-jupiter", "5.11.4")
    testImplementation("org.assertj", "assertj-core", "3.27.3")
    testImplementation("io.kotest", "kotest-runner-junit5", "5.9.1")
}

tasks {
    test {
        useJUnitPlatform()
    }
    ktlint {
        verbose.set(true)
    }
}
