import org.gradle.jvm.tasks.Jar
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(deps.plugins.android.kotlinMultiplatformLibrary)
    alias(deps.plugins.jetbrains.compose)
    alias(deps.plugins.jetbrains.dokka)
    alias(deps.plugins.jetbrains.kotlin.composeCompiler)
    alias(deps.plugins.jetbrains.kotlin.multiplatform)
    alias(libs.plugins.vanniktechMavenPublish)
}

group = "dev.sergiobelda.pigment"
version = libs.versions.pigment.get()

kotlin {
    android {
        namespace = "dev.sergiobelda.pigment"
        compileSdk {
            version = release(deps.versions.android.compileSdk.get().toInt()) {
                minorApiLevel = 1
            }
        }
        minSdk = deps.versions.android.minSdk.get().toInt()

        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }

        androidResources.enable = true

        withHostTest { isIncludeAndroidResources = true }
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
            implementation(deps.jetbrains.compose.componentsResources)
            implementation(deps.jetbrains.compose.material3)
            implementation(deps.jetbrains.compose.ui)
        }
    }
}

mavenPublishing {
    publishToMavenCentral()

    signAllPublications()
}

tasks.withType<Jar> {
    from(file("$rootDir/${projects.pigment.name}/samples/src/main/kotlin"))
}

compose.resources {
    packageOfResClass = "dev.sergiobelda.pigment.resources"
}

dokka {
    dokkaSourceSets.configureEach {
        // https://github.com/Kotlin/dokka/issues/3701
        // samples.from( "$rootDir/${projects.pigment.name}/samples/src/commonMain/kotlin")
    }
}
