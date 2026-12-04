// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    // Fija la versión de Kotlin que usa el Kotlin integrado de AGP 9 (no se aplica en :app)
    alias(libs.plugins.kotlin.android) apply false
}
