package com.example.marketcoinslist.ui_element

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun GlassBox(
    modifier: Modifier = Modifier,
    cornerRadius: Float = 0f,
    content: @Composable () -> Unit
)