@file:OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)

plugins {
    alias(libs.plugins.kotlin.multiplatform)
}

val contractVersion = providers.gradleProperty("contractVersion").get()

kotlin {
    jvmToolchain(21)
    jvm()
    wasmJs { browser() }
    sourceSets.commonMain.dependencies {
        implementation("io.github.hvtklab.heroai.contract:hero-ai-contract:$contractVersion")
    }
}
