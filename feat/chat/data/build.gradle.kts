plugins {
	alias(libs.plugins.convention.kmp.library)
}

kotlin {
	sourceSets {
		commonMain {
			dependencies {
				implementation(libs.kotlin.stdlib)

				implementation(projects.core.domain)
				implementation(projects.feat.chat.domain)
				implementation(projects.feat.chat.db)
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