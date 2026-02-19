import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget

plugins {
	alias(libs.plugins.convention.kmp.library)
	alias(libs.plugins.convention.buildkonfig)
}

kotlin {
	sourceSets {
		commonMain {
			dependencies {
				implementation(projects.core.domain)
				implementation(projects.feat.chat.domain)
				implementation(projects.feat.chat.db)

				implementation(libs.kotlin.stdlib)
				implementation(libs.bundles.ktor.common)
				implementation(libs.koin.core)
			}
		}

		androidMain {
			dependencies {
				implementation(libs.koin.android)
				implementation(libs.androidx.lifecycle.process)
			}
		}

		iosMain {
			dependencies {

			}
		}
	}

	targets.withType<KotlinNativeTarget> {
		compilations.getByName("main") {
			cinterops {
				create("network") {
					defFile(file("src/nativeInterop/cinterop/network.def"))
				}
			}
		}
	}

}