package com.example.marketcoinslist.ui_element

import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.unit.dp

@Composable
actual fun Modifier.glassBackground(
    cornerRadius: Float,
    alpha: Float
): Modifier {
    return this
        .blur(radius = 20.dp, edgeTreatment = BlurredEdgeTreatment.Unbounded)
        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = alpha))
}