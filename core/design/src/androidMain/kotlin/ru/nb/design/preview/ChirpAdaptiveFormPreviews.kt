package ru.nb.design.preview

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import ru.nb.design.components.brand.ChirpBrandLogo
import ru.nb.design.components.layouts.ChirpAdaptiveFormLayout
import ru.nb.design.theme.ShineTheme

@Composable
@PreviewLightDark
@PreviewScreenSizes
fun ChirpAdaptiveFormLayoutLightPreview() {
	ShineTheme {
		ChirpAdaptiveFormLayout(
			headerText = "Welcome to Chirp!",
			errorText = "Login failed!",
			logo = { ChirpBrandLogo() },
			formContent = {
				Text(
					text = "Sample form title",
					style = MaterialTheme.typography.bodyLarge,
					color = MaterialTheme.colorScheme.onSurface
				)
				Text(
					text = "Sample form title 2",
					style = MaterialTheme.typography.bodyLarge,
					color = MaterialTheme.colorScheme.onSurface
				)
			}
		)
	}
}