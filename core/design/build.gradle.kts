plugins {
	alias(libs.plugins.convention.cmp.library)
}

kotlin {
	sourceSets {
		commonMain {
			dependencies {
				implementation(projects.core.presenter)

				implementation(libs.kotlin.stdlib)
				implementation(libs.jetbrains.compose.resources)
				implementation(libs.jetbrains.compose.preview)

			}
		}

		androidMain {
			dependencies {

			}
		}

		iosMain {
			dependencies {

			}
		}
	}

}