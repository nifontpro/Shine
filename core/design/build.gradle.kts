plugins {
	alias(libs.plugins.convention.cmp.library)
}

kotlin {
	sourceSets {
		commonMain {
			dependencies {
				implementation(libs.kotlin.stdlib)
				// Add KMP dependencies here
				implementation(compose.components.resources)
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