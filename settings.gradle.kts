rootProject.name = "lib-kotlin-webpub-manifest"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        mavenLocal()
        maven("https://devserver3.ustadmobile.com/maven2/")
    }
}

include(":weppub-model")
include(":webpub-resources")
include(":webpub-resources-db")
include(":webpub-resource-http")
include(":webpub-resource-repository")
