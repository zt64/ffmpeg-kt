package dev.zt64.ffmpegkt.gradle

import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import com.android.build.api.withAndroid
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class KmpBasePlugin : Plugin<Project> {
    override fun apply(target: Project) {
        setupKmp(target)
    }

    @OptIn(ExperimentalKotlinGradlePluginApi::class)
    private fun setupKmp(target: Project) {
        target.apply(plugin = "org.jetbrains.kotlin.multiplatform")
        target.apply(plugin = "com.android.kotlin.multiplatform.library")

        target.configure<KotlinMultiplatformExtension> {
            jvmToolchain(17)

            applyDefaultHierarchyTemplate {
                common {
                    group("jvmCommon") {
                        @Suppress("UnstableApiUsage")
                        withAndroid()
                        withJvm()
                    }
                }
            }

            jvm()

            native()

            compilerOptions {
                freeCompilerArgs.addAll("-Xexpect-actual-classes")
            }

            sourceSets.apply {
                val libs = project.extensions.getByType<VersionCatalogsExtension>().named("libs")

                commonTest {
                    dependencies {
                        implementation(kotlin("test"))

                        implementation(libs.findLibrary("okio").get())
                        implementation(libs.findLibrary("okio-fakefilesystem").get())

                        if (target.name != "testing") {
                            implementation(project(":testing"))
                        }
                    }
                }

                nativeMain.languageSettings {
                    optIn("kotlinx.cinterop.ExperimentalForeignApi")
                }
            }

            targets.withType(KotlinMultiplatformAndroidLibraryTarget::class.java).configureEach {
                namespace = "dev.zt64.ffmpegkt"
                compileSdk = 36
                minSdk = 21
            }
        }
    }
}