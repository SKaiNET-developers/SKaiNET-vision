pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    // Resolved once, here, for the whole build: sk.ainet.multiplatform (applied per module) and
    // sk.ainet.npm-pins (applied once at the root) come from the same implementation jar, and
    // Gradle can only pin one version per plugin ID when it is resolved centrally.
    plugins {
        id("sk.ainet.multiplatform") version "1.1.0"
        id("sk.ainet.npm-pins") version "1.1.0"
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "skainet-vision"

include("vision-image")
include("vision-transform")
include("vision-media")
include("samples:grayscale-cli")
