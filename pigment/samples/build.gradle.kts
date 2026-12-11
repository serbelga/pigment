import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(deps.plugins.android.kotlinMultiplatformLibrary)
    alias(deps.plugins.jetbrains.kotlin.composeCompiler)
    alias(deps.plugins.jetbrains.compose)
    alias(deps.plugins.jetbrains.kotlin.multiplatform)
}

kotlin {
    android {
        namespace = "dev.sergiobelda.pigment.samples"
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
    iosArm64()
    iosSimulatorArm64()
    js {
        browser()
        binaries.executable()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(projects.pigment)

            implementation(deps.jetbrains.compose.foundation)
            implementation(deps.jetbrains.compose.ui)
            implementation(deps.jetbrains.compose.uiToolingPreview)
        }
    }
}

dependencies {
    androidRuntimeClasspath(deps.jetbrains.compose.uiTooling)
}
