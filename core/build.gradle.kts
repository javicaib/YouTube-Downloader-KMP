plugins {
    alias(libs.plugins.kotlinJvm)
}

dependencies {
    testImplementation(libs.junit.jupiter)
    testImplementation(kotlin("test"))
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:${libs.versions.kotlinx.coroutines.get()}")
    testRuntimeOnly(libs.platform.junit.platform.launcher)
}

tasks.withType<Test> {
    useJUnitPlatform()
}