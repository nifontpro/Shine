plugins {
	alias(libs.plugins.convention.cmp.application)
	alias(libs.plugins.compose.hot.reload)
	alias(libs.plugins.conveyor)
}

kotlin {
	androidLibrary {
		namespace = "ru.nb.shine.shared"
		compileSdk = 36
		minSdk = 26

		androidResources {
			enable = true
		}
	}

	sourceSets {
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

			implementation(libs.bundles.koin.common)

			implementation(libs.jetbrains.compose.runtime)
			implementation(libs.jetbrains.compose.foundation)
			implementation(libs.jetbrains.compose.material3)
			implementation(libs.jetbrains.compose.ui)
			implementation(libs.jetbrains.compose.resources)
			implementation(libs.jetbrains.compose.preview)
			implementation(libs.jetbrains.compose.viewmodel)
			implementation(libs.jetbrains.lifecycle.compose)
		}

		desktopMain.dependencies {
			implementation(projects.core.presenter)
			implementation(compose.desktop.currentOs)
			implementation(libs.kotlinx.coroutines.swing)
			implementation(libs.kotlin.stdlib)
			implementation(libs.koin.compose)
			implementation(libs.koin.compose.viewmodel)
			implementation(libs.koin.compose.viewmodel)
			implementation(libs.jsystemthemedetector)

			implementation(compose.desktop.linux_x64)
			implementation(compose.desktop.linux_arm64)
			implementation(compose.desktop.macos_x64)
			implementation(compose.desktop.macos_arm64)
			implementation(compose.desktop.windows_x64)
			implementation(compose.desktop.windows_arm64)
		}
	}
}

//compose.resources {
//	packageOfResClass = "ru.nb.shine.shared"
//}

compose.desktop {
	application {
		mainClass = "ru.nb.shine.MainKt"

		nativeDistributions {
			packageName = "ru.nb.shine"
		}
	}
}
