package com.waenhancer.config;

import androidx.annotation.Nullable;

/** Hook loading modes. Lightweight and Customized follow the same rules as the settings screen. */
public final class HookingModePolicy {
    public static final String KEY = "hooking_mode";
    public static final String CUSTOMIZATIONS_KEY = "hooking_mode_customizations";
    public static final String LIGHTWEIGHT = "lightweight";
    public static final String BALANCED = "balanced";
    public static final String COMPATIBILITY = "compatibility";
    public static final String CUSTOMIZED = "customized";

    private HookingModePolicy() {}

    public static String normalize(@Nullable String stored, boolean isPro) {
        String mode = stored == null ? BALANCED : stored.trim();
        if (LIGHTWEIGHT.equals(mode) || CUSTOMIZED.equals(mode)) {
            return isPro ? mode : BALANCED;
        }
        if (BALANCED.equals(mode) || COMPATIBILITY.equals(mode)) return mode;
        return BALANCED;
    }
}
