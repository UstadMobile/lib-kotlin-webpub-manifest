plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidKotlinMultiplatformLibrary)
    id("maven-publish")
}

kotlin {
    android {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        namespace = "org.openeel.lib.webpub.resources.repository"
        minSdk = libs.versions.android.minSdk.get().toInt()
    }

    jvmToolchain(libs.versions.jvm.toolchain.get().toInt())

    jvm()

    sourceSets {
        commonMain.dependencies {
            api(projects.webpubResources)
            api(libs.openeel.dataloadstate)
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}