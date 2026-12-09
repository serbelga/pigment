plugins {
    alias(deps.plugins.android.application) apply false
    alias(deps.plugins.android.library) apply false
    alias(deps.plugins.android.kotlinMultiplatformLibrary) apply false
    alias(deps.plugins.jetbrains.dokka) apply false
    alias(deps.plugins.jetbrains.kotlin.composeCompiler) apply false
    alias(deps.plugins.jetbrains.kotlin.jvm) apply false
    alias(deps.plugins.jetbrains.kotlin.multiplatform) apply false
    alias(libs.plugins.paparazzi) apply false
    alias(deps.plugins.sergiobelda.convention.spotless)
}
