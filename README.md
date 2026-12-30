## lib-opds-model

Kotlinx Serialization model for OPDS 2.0 and Readium web publication manifests.

### Building and publishing

Requires the Android SDK (set `sdk.dir` in `local.properties` or the `ANDROID_HOME` environment
variable).

```shell
./gradlew build
./gradlew publishToMavenLocal
```

### Using as a dependency

Maven coordinates: `org.openeel.libwebpubmanifest:weppub-model:1.0.0` (Kotlin Multiplatform: Android and
JVM).

```kotlin
repositories {
    mavenLocal()
}

dependencies {
    implementation("org.openeel.libwebpubmanifest:weppub-model:1.0.0")
    implementation("org.openeel.libwebpubmanifest:webpub-resources:1.0.0")
}
```

The `webpub-resources` artifact provides the OPDS feed and publication datasource interfaces.
