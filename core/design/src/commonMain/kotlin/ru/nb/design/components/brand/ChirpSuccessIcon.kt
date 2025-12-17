package ru.nb.design.components.brand

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.vectorResource
import ru.nb.design.theme.extended
import shine.core.design.generated.resources.Res
import shine.core.design.generated.resources.success_checkmark

@Composable
fun ChirpSuccessIcon(
	modifier: Modifier = Modifier
) {
	Icon(
		imageVector = vectorResource(Res.drawable.success_checkmark),
		contentDescription = null,
		tint = MaterialTheme.colorScheme.extended.success,
		modifier = modifier
	)
}