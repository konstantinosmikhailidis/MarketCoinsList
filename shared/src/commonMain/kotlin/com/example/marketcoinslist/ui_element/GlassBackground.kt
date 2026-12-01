package com.example.marketcoinslist.ui_element

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun Modifier.glassBackground(
    cornerRadius: Float = 0f,
    alpha: Float = 0.5f
): Modifier