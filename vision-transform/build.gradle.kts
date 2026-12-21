plugins {
    alias(libs.plugins.skainet.multiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.vanniktech.mavenPublish)
}

// Image steps for the general transform pipeline of the SKaiNET engine (skainet-data-transform).
// Targets: gradle.properties (skainet.targets). kotlin-test in commonTest is automatic.
skainet {
    namespace = "sk.ainet.vision.transform"
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(project(":vision-image"))
            api(libs.skainet.data.transform)
            api(libs.skainet.lang.core)
        }
        commonTest.dependencies {
            implementation(libs.kotlinx.coroutines.test)
        }
        jvmTest.dependencies {
            implementation(libs.skainet.backend.cpu)
        }
    }
}
