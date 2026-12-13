import org.gradle.api.artifacts.component.ModuleComponentIdentifier

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "com.lcy.spatiallearning"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.lcy.spatiallearning"
        minSdk = 35
        targetSdk = 35
        testInstrumentationRunner = "com.lcy.spatiallearning.P05StorageProbe"
        versionCode = 6
        versionName = "0.1.3"

        ndk { abiFilters.add("arm64-v8a") }
    }

    buildTypes {
        debug { versionNameSuffix = "-dev" }
        release {
            versionNameSuffix = "-p14"
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    testOptions { unitTests.all { it.systemProperty("content.dir", file("src/main/assets/content").absolutePath) } }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(project(":core"))
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")
    testImplementation("junit:junit:4.13.2")
    implementation(libs.androidx.core.ktx)
    implementation(platform(libs.spatial.bom))
    implementation(libs.spatial.core)
    implementation(libs.spatial.ui.platform)
    implementation(libs.spatial.ui.foundation)
    implementation(libs.spatial.ui.design)
    implementation(libs.spatial.ui.sense)
    implementation(libs.spatial.ui.tracking)
    implementation(libs.androidx.ui.tooling)
    implementation(libs.androidx.annotation)
    implementation(libs.androidx.appcompat)
    debugImplementation(libs.androidx.ui.tooling.preview)
}

configurations.all {
    resolutionStrategy {
        exclude("androidx.compose.ui", "ui")
        exclude("androidx.compose.ui", "ui-graphics")
        exclude("androidx.compose.ui", "ui-text")
        exclude("androidx.compose.foundation", "foundation")
    }
}

val releaseRuntime = configurations.matching { it.name == "releaseRuntimeClasspath" }
releaseRuntime.configureEach { resolutionStrategy.activateDependencyLocking() }
dependencyLocking { lockMode.set(LockMode.STRICT) }

// Preserve coordinates alongside the exact AAR/JAR files for the APK notice audit.
tasks.register("releaseNoticeInputs") {
    val inventory = layout.buildDirectory.file("reports/p15-notices/runtime.tsv")
    doLast {
        val rows = releaseRuntime.single().incoming.artifacts.artifacts.mapNotNull { artifact ->
            val id = artifact.id.componentIdentifier as? ModuleComponentIdentifier
            id?.let { "${it.group}:${it.module}:${it.version}\t${artifact.file.absolutePath}" }
        }
        inventory.get().asFile.apply {
            parentFile.mkdirs()
            writeText(rows.sorted().joinToString("\n", postfix = "\n"))
        }
    }
}
