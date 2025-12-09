package ru.nb.design.components.brand

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.vectorResource
import shine.core.design.generated.resources.Res
import shine.core.design.generated.resources.logo_chirp

@Composable
fun ChirpBrandLogo(
	modifier: Modifier = Modifier
) {
	Icon(
		imageVector = vectorResource(Res.drawable.logo_chirp),
		contentDescription = null,
		tint = MaterialTheme.colorScheme.primary,
		modifier = modifier
	)
}