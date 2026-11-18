package com.example.marketcoinslist.ui_element

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import platform.UIKit.UIColor
import platform.UIKit.UIBlurEffect
import platform.UIKit.UIBlurEffectStyle
import platform.UIKit.UIVisualEffectView
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.UIKitInteropProperties

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun GlassBox(
    modifier: Modifier,
    cornerRadius: Float,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius.dp))
            // Полупрозрачный темный фон (подберите alpha под ваш дизайн)
            .background(Color(0xFF1E1E24).copy(alpha = 0.85f))
            // Тонкая светлая рамка для эффекта "стекла"
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.1f),
                shape = RoundedCornerShape(cornerRadius.dp)
            )
    ) {

        content()
    }
}