import org.gradle.accessors.dm.LibrariesForLibs
import org.gradle.kotlin.dsl.the

plugins {
    java
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "java-library")

    group = "com.brm.aoc"
    version = "0.0.1"

    repositories {
        mavenCentral()
        mavenLocal()
    }

    tasks.test {
        useJUnitPlatform()
    }

    val libs = rootProject.the<LibrariesForLibs>()

    dependencies {
        testImplementation(libs.assertj.core)
        testRuntimeOnly(libs.slf4j.simple)
        testImplementation(platform(libs.junit.bom))
        testImplementation(libs.junit.jupiter)
        testRuntimeOnly(libs.junit.platform.launcher)

        implementation(libs.fastutil)
        implementation(libs.slf4j.api)
        implementation(libs.aspectj.rt)
        implementation(libs.jakarta.annotations)
    }
}