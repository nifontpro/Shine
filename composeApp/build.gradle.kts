plugins {
	alias(libs.plugins.convention.cmp.application)
	alias(libs.plugins.compose.hot.reload)
}

kotlin {
	sourceSets {
		androidMain.dependencies {
			implementation(compose.preview)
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

			implementation(compose.runtime)
			implementation(compose.foundation)
			implementation(compose.material3)
			implementation(compose.ui)
			implementation(compose.components.resources)
			implementation(compose.components.uiToolingPreview)
			implementation(libs.jetbrains.compose.viewmodel)
			implementation(libs.jetbrains.lifecycle.compose)
		}
	}
}
