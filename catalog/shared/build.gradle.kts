import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("multiplatform")
    alias(deps.plugins.android.kotlinMultiplatformLibrary)
    alias(deps.plugins.jetbrains.kotlin.composeCompiler)
    alias(deps.plugins.jetbrains.compose)
}

group = "dev.sergiobelda.pigment.catalog"

kotlin {
    android {
        namespace = "dev.sergiobelda.pigment.catalog"

        compileSdk {
            version = release(deps.versions.android.compileSdk.get().toInt()) {
                minorApiLevel = 1
            }
        }
        minSdk = deps.versions.android.minSdk.get().toInt()

        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }
    jvm()
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "catalog"
            isStatic = true
        }
    }
    js {
        browser()
        useEsModules()
        binaries.executable()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(projects.pigment)
            implementation(projects.pigment.samples)

            api(deps.jetbrains.compose.componentsResources)
            api(deps.jetbrains.compose.material3)
            api(deps.jetbrains.compose.ui)
            implementation(deps.jetbrains.kotlinx.collections.immutable)
        }
        all {
            languageSettings.optIn("kotlin.RequiresOptIn")
        }
    }
}
