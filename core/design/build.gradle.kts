plugins {
	alias(libs.plugins.convention.cmp.library)
}

kotlin {
	sourceSets {
		commonMain {
			dependencies {
				implementation(projects.core.presenter)

				implementation(libs.kotlin.stdlib)
				implementation(compose.components.resources)
				implementation(compose.components.uiToolingPreview)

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