package ru.nb.design.preview

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import ru.nb.design.components.layouts.ChirpAdaptiveResultLayout
import ru.nb.design.theme.ShineTheme

@Composable
@PreviewLightDark
@PreviewScreenSizes
fun ChirpAdaptiveResultLayoutPreview() {
	ShineTheme {
		ChirpAdaptiveResultLayout(
			modifier = Modifier
				.fillMaxSize(),
			content = {
				Text(
					text = "Registration successful!",
					style = MaterialTheme.typography.titleLarge,
					color = MaterialTheme.colorScheme.onSurface
				)
				Text(
					text = "Login to continue",
					style = MaterialTheme.typography.titleLarge,
					color = MaterialTheme.colorScheme.onSurface
				)
			}
		)
	}
}