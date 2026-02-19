plugins {
	alias(libs.plugins.convention.cmp.feature)
}

kotlin {
	sourceSets {
		commonMain {
			dependencies {
				implementation(projects.feat.auth.domain)
				implementation(projects.core.domain)
				implementation(projects.core.design)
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