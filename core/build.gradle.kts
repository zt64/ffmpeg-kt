plugins {
    id("kmp-lib")
    alias(libs.plugins.ksp)
}

description = "FFmpeg-kt core functionality, including the FFmpeg API and common data structures"

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                api(libs.coroutines.core)
            }
        }

        jvmCommonMain {
            dependencies {
                api(libs.ffmpeg)
            }
        }
    }
}