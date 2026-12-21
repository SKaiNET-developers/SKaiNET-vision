// Root build: plugins are declared `apply false` so that every subproject's plugin application
// resolves from one shared classloader scope.
plugins {
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.androidMultiplatformLibrary) apply false
    alias(libs.plugins.vanniktech.mavenPublish) apply false
    // Applied for real: sk.ainet.npm-pins is scoped to the root project, and sk.ainet.multiplatform
    // refuses to configure a js or wasmJs target without it.
    alias(libs.plugins.skainet.npmPins)
}

// GROUP and VERSION_NAME come from gradle.properties, the keys the vanniktech Maven publish plugin
// reads, so that dependencies between modules resolve to the published coordinates in every POM.
allprojects {
    group = providers.gradleProperty("GROUP").getOrElse("sk.ainet.vision")
    version = providers.gradleProperty("VERSION_NAME").getOrElse("unspecified")
}
