/*
 * Written by KnightHat. Dedicated to the public domain under CC0 1.0 Universal
 * (https://creativecommons.org/publicdomain/zero/1.0/). No rights reserved.
 *
 * SPDX-License-Identifier: CC0-1.0
 */

import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    // What JitPack builds, every target this machine can build is published
    `maven-publish`
}

group = "me.knighthat"
// A release is a git tag, and JitPack gives its name here. Anything else is not a release.
version = System.getenv("VERSION") ?: "1.0.0-SNAPSHOT"

// The license goes with everything that is published, in the jars and in the POMs
tasks.withType<Jar>().configureEach {
    from(layout.projectDirectory.file("LICENSE")) { into("META-INF") }
}
publishing.publications.withType<MavenPublication>().configureEach {
    pom {
        name = "kreate-common"
        description = "Words the Kreate libraries share, like where a song comes from"
        url = "https://github.com/knighthat/kreate-common"
        licenses {
            license {
                name = "CC0 1.0 Universal"
                url = "https://creativecommons.org/publicdomain/zero/1.0/legalcode"
            }
        }
        developers {
            developer {
                id = "knighthat"
                name = "KnightHat"
                url = "https://github.com/knighthat"
            }
        }
        scm {
            url = "https://github.com/knighthat/kreate-common"
            connection = "scm:git:https://github.com/knighthat/kreate-common.git"
        }
    }
}

// Only vocabulary: enums, ids and small data classes, in common code. No dependencies, so it can
// go in any library without dragging anything along.
kotlin {
    android {
        namespace = "me.knighthat.kreate.common"
        compileSdk {
            version = release(37) { minorApiLevel = 1 }
        }
        minSdk = libs.versions.minSdk.get().toInt()
        compilerOptions.jvmTarget = JvmTarget.JVM_17

        withHostTest {}
    }
    jvm {
        compilerOptions.jvmTarget = JvmTarget.JVM_17
    }
    // JitPack builds on Linux, where Apple targets publish metadata pointing at jars that are never
    // built, so consumers get 404s. Only JitPack leaves them out. Anyone building this as a
    // submodule, on a Mac or not, still gets them.
    if (System.getenv("JITPACK") != "true") {
        iosArm64()
        iosSimulatorArm64()
        iosX64()
        macosArm64()
        tvosArm64()
        tvosSimulatorArm64()
        watchosArm64()
        watchosDeviceArm64()
        watchosSimulatorArm64()
    }
    linuxX64()
    linuxArm64()
    mingwX64()
    js {
        browser()
        nodejs()
    }
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        nodejs()
    }

    sourceSets {
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
