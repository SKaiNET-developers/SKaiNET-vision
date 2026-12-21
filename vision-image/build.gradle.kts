plugins {
    alias(libs.plugins.skainet.multiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.vanniktech.mavenPublish)
}

// Targets: gradle.properties (skainet.targets). kotlin-test in commonTest is automatic.
skainet {
    namespace = "sk.ainet.vision.image"
    // PlatformBitmapImage is an expect class.
    expectActualClasses = true
}

kotlin {
    // Keep the default groups (iosMain, linuxMain, ...) despite the manual dependsOn edges below.
    applyDefaultHierarchyTemplate()

    sourceSets {
        val commonMain by getting {
            dependencies {
                api(libs.skainet.lang.core)
            }
        }

        // These targets all store pixels in Kotlin byte arrays. A real intermediate source set,
        // not a shared srcDir: Dokka rejects files that belong to more than one source set.
        val packedMain by creating { dependsOn(commonMain) }
        listOf(iosMain, linuxMain, jsMain, wasmJsMain).forEach { sourceSet ->
            sourceSet { dependsOn(packedMain) }
        }

        jvmTest.dependencies {
            implementation(libs.skainet.backend.cpu)
        }
    }
}
