package com.waenhancer.hooking;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.waenhancer.config.HookingModePolicy;

/**
 * Decides when each hook is installed.
 * Maximum compatibility loads everything at startup. Balanced does the same so features
 * are not missed. Lightweight waits for the matching screen.
 */
public final class HookingEngine {
    private HookingEngine() {}

    public enum Installation { STARTUP, LAZY_HOME, LAZY_CONVERSATION, LAZY_MEDIA }

    public static final class FeaturePolicy {
        @Nullable public final PreHook preHook;
        public FeaturePolicy(@Nullable PreHook preHook) { this.preHook = preHook; }
        public interface PreHook { void apply(@NonNull SharedPreferences prefs); }
    }

    @NonNull
    public static FeaturePolicy policyFor(@NonNull String className) {
        return new FeaturePolicy(null);
    }

    @NonNull
    public static Installation effectiveInstallation(@Nullable FeaturePolicy policy, @NonNull String mode) {
        // Every mode installs at startup. Deferred installers miss features when WhatsApp
        // opens straight into a chat, and this edition does not ship the private lazy map.
        return Installation.STARTUP;
    }

    @NonNull
    public static LazyHookCoordinator.Screen screenFor(@NonNull Installation installation) {
        switch (installation) {
            case LAZY_CONVERSATION: return LazyHookCoordinator.Screen.CONVERSATION;
            case LAZY_MEDIA: return LazyHookCoordinator.Screen.MEDIA;
            case LAZY_HOME:
            case STARTUP:
            default: return LazyHookCoordinator.Screen.HOME;
        }
    }
}
