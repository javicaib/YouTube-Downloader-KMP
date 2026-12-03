plugins {
    alias(libs.plugins.kotlinJvm)
    kotlin("plugin.spring") version "2.4.21"
    id("org.springframework.boot") version "4.2.0"
    id("io.spring.dependency-management") version "1.1.7"
}

dependencies {
    implementation(project(":core"))
    implementation(libs.spring.boot.starter.webflux)
    implementation(libs.reactor.kotlin.extensions)
    implementation(libs.kotlin.reflect)
    implementation(libs.kotlinx.coroutines.reactor)
    implementation(libs.jackson.kotlin)
    implementation(libs.spring.boot.configuration.processor)
    implementation(libs.spring.boot.starter.data.r2dbc)
    testImplementation(libs.spring.boot.starter.webflux.test)
    testImplementation(libs.jetbrains.kotlin.test.junit5)
    testImplementation(libs.jetbrains.kotlinx.coroutines.test)
    developmentOnly(libs.spring.boot.devtools)
    runtimeOnly(libs.postgresql)
    runtimeOnly(libs.r2dbc.postgresql)
    testRuntimeOnly(libs.platform.junit.platform.launcher)
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
