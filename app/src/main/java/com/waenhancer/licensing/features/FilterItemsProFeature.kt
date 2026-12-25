package com.waenhancer.licensing.features

import android.content.SharedPreferences
import android.view.View

object FilterItemsProFeature {
    @JvmStatic
    fun applyProFilter(
        target: View,
        behavior: String,
        color: Int,
        opacity: Int,
        scale: Float,
        prefs: SharedPreferences
    ) {
        when (behavior) {
            "color" -> if (color != 0) target.setBackgroundColor(color)
            "opacity" -> target.alpha = (opacity.coerceIn(0, 100)) / 100f
            "resize" -> if (scale > 0f) {
                target.scaleX = scale
                target.scaleY = scale
            }
        }
    }
}
