@file:OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.binary.compatibility.validator)
    `maven-publish`
}

val contractVersion: String = providers.gradleProperty("version").orNull
    ?.takeIf { it != "unspecified" }
    ?: "0.1.0-SNAPSHOT"

group = "io.github.hvtklab.heroai.contract"
version = contractVersion

kotlin {
    jvmToolchain(21)
    jvm()
    wasmJs {
        browser()
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinx.serialization.json)
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

val updateFixturesProvider = providers.gradleProperty("updateFixtures").orElse("false")
val fixturesDirProvider = layout.projectDirectory.dir("fixtures")

tasks.withType<Test>().configureEach {
    systemProperty("updateFixtures", updateFixturesProvider.get())
    systemProperty("fixturesDir", fixturesDirProvider.asFile.absolutePath)
}

publishing {
    repositories.maven {
        name = "GitHubPackages"
        url = uri("https://maven.pkg.github.com/hvtk-lab/hero-ai-contract")
        credentials {
            username = providers.environmentVariable("GITHUB_ACTOR").orNull
            password = providers.environmentVariable("GITHUB_TOKEN").orNull
        }
    }
}
