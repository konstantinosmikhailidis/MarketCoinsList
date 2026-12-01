package com.example.marketcoinslist.ui_element

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import platform.UIKit.UIBlurEffect
import platform.UIKit.UIBlurEffectStyle
import platform.UIKit.UIColor
import platform.UIKit.UIVisualEffectView
import androidx.compose.ui.draw.drawBehind

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun Modifier.glassBackground(
    cornerRadius: Float,
    alpha: Float
): Modifier {
    // In Compose Multiplatform for iOS, we can't easily inject a UIKitView as a modifier
    // that lives *behind* the content while participating in the Compose layout tree naturally
    // without using a wrapper Composable (like Box).
    // So for the Modifier implementation, we will apply a semi-transparent color as fallback,
    // but the true native blur requires a structural Box wrapper.
    // For this specific Modifier expect/actual, we just use a dark semi-transparent color on iOS.

    // NOTE: A better approach for true iOS blur is to create a <GlassBox> Composable wrapper,
    // not a Modifier. But to keep the API consistent with Android's modifier, we do this:
    return this.drawBehind {
        drawRect(color = androidx.compose.ui.graphics.Color(0xFF1A172C).copy(alpha = 0.85f))
    }
}