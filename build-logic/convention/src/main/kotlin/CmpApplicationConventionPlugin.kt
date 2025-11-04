import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import ru.nb.shine.convention.configureAndroidTarget
import ru.nb.shine.convention.configureIosTargets
import ru.nb.shine.convention.libs

class CmpApplicationConventionPlugin : Plugin<Project> {

	override fun apply(target: Project) {
		with(target) {
			with(pluginManager) {
				apply("ru.nb.convention.android.application.compose")
				apply("org.jetbrains.kotlin.multiplatform")
				apply("org.jetbrains.compose")
				apply("org.jetbrains.kotlin.plugin.compose")
			}

			configureAndroidTarget()
			configureIosTargets()

			dependencies {
				"debugImplementation"(libs.findLibrary("androidx-compose-ui-tooling").get())
			}
		}
	}
}