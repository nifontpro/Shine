import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
	alias(libs.plugins.kotlin.multiplatform)
	alias(libs.plugins.convention.android.application)
	alias(libs.plugins.compose.multiplatform)
	alias(libs.plugins.compose.compiler)
	alias(libs.plugins.compose.hot.reload)
}

kotlin {
	androidTarget {
		compilerOptions {
			jvmTarget.set(JvmTarget.JVM_17)
		}
	}

	listOf(
		iosArm64(),
		iosSimulatorArm64()
	).forEach { iosTarget ->
		iosTarget.binaries.framework {
			baseName = "ComposeApp"
			isStatic = true
		}
	}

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

dependencies {
	debugImplementation(compose.uiTooling)
}
