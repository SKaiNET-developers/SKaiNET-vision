plugins {
    alias(libs.plugins.kotlinJvm)
    application
}

dependencies {
    implementation(project(":vision-image"))
    implementation(libs.skainet.lang.core)
    implementation(libs.skainet.lang.models)
    implementation(libs.skainet.backend.cpu)
    testImplementation(kotlin("test"))
}

application {
    mainClass.set("sk.ainet.apps.grayscale.GrayscaleImageCliKt")
}
