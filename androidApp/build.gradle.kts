plugins {
	alias(libs.plugins.convention.android.application.compose)
//	alias(libs.plugins.google.services) // firebase push notification
}

dependencies {
	implementation(projects.composeApp)
	implementation(libs.koin.android)
	implementation(libs.core.splashscreen)
	implementation(libs.androidx.core.ktx)
	implementation(libs.androidx.activity.compose)
}