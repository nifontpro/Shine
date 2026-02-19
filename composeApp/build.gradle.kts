plugins {
	alias(libs.plugins.convention.cmp.application)
	alias(libs.plugins.compose.hot.reload)
}

kotlin {
	androidLibrary {
		compileSdk = 36
		minSdk = 26
		namespace = "ru.nb.shine.composeapp"
		experimentalProperties["android.experimental.kmp.enableAndroidResources"] = true
	}

	sourceSets {
		androidMain.dependencies {
			implementation(libs.androidx.compose.ui.tooling.preview)
			implementation(libs.androidx.activity.compose)
		}
		commonMain.dependencies {
			implementation(projects.core.domain)
			implementation(projects.core.presenter)
			implementation(projects.core.design)
			implementation(projects.core.data)

			implementation(projects.feat.auth.domain)
			implementation(projects.feat.auth.presenter)

			implementation(projects.feat.chat.domain)
			implementation(projects.feat.chat.presenter)
			implementation(projects.feat.chat.data)
			implementation(projects.feat.chat.db)

			implementation(libs.jetbrains.compose.runtime)
			implementation(libs.jetbrains.compose.foundation)
			implementation(libs.jetbrains.compose.material3)
			implementation(libs.jetbrains.compose.ui)
			implementation(libs.jetbrains.compose.resources)
			implementation(libs.jetbrains.compose.preview)
			implementation(libs.jetbrains.compose.viewmodel)
			implementation(libs.jetbrains.lifecycle.compose)
		}
	}
}
