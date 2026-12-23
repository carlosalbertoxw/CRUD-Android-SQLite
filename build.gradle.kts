// Archivo raíz: solo declara los plugins que usarán los módulos.
buildscript {
    // Versiones sin vulnerabilidades conocidas para lo que arrastran los
    // plugins (ver [bundles] en gradle/libs.versions.toml).
    configurations.classpath {
        libs.bundles.herramientas.seguras
            .get()
            .forEach { resolutionStrategy.force("${it.module}:${it.version}") }
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    // AGP 9 compila Kotlin por sí mismo; declarar el plugin aquí (sin aplicarlo)
    // solo sirve para usar una versión de Kotlin más reciente que la de AGP.
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.room) apply false
    alias(libs.plugins.ktlint) apply false
}
