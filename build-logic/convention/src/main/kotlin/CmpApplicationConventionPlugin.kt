import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import ru.nb.shine.convention.configureAndroidLibraryTarget
import ru.nb.shine.convention.configureIosTargets
import ru.nb.shine.convention.libs

class CmpApplicationConventionPlugin : Plugin<Project> {

	override fun apply(target: Project) {
		with(target) {
			with(pluginManager) {
				apply("com.android.kotlin.multiplatform.library")
				apply("org.jetbrains.kotlin.multiplatform")
				apply("org.jetbrains.compose")
				apply("org.jetbrains.kotlin.plugin.compose")
			}

			configureAndroidLibraryTarget()
			configureIosTargets()

			dependencies {
				"androidMainImplementation"(libs.findLibrary("androidx-compose-ui-tooling").get())
			}
		}
	}
}