plugins {
    kotlin("multiplatform")
    alias(deps.plugins.jetbrains.kotlin.composeCompiler)
    alias(deps.plugins.jetbrains.compose)
}

kotlin {
    js {
        outputModuleName = "catalog"
        browser {
            commonWebpackConfig {
                outputFileName = "catalog.js"
            }
        }
        binaries.executable()
        useEsModules()
    }

    sourceSets {
        jsMain.dependencies {
            implementation(projects.catalog.shared)
        }
    }
}
