plugins {
	alias(libs.plugins.convention.kmp.library)
}

kotlin {
	sourceSets {
		commonMain {
			dependencies {
				implementation(libs.kotlin.stdlib)

				implementation(projects.feat.auth.domain)
				implementation(projects.core.domain)
				implementation(projects.core.design)
				implementation(projects.core.presenter)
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