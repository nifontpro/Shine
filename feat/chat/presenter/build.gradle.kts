plugins {
	alias(libs.plugins.convention.kmp.library)
}

kotlin {
	sourceSets {
		commonMain {
			dependencies {
				implementation(libs.kotlin.stdlib)

				implementation(projects.core.domain)
				implementation(projects.core.design)
				implementation(projects.feat.chat.domain)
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