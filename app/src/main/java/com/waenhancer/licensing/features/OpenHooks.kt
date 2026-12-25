package com.waenhancer.licensing.features

import android.content.Context
import android.content.SharedPreferences
import com.waenhancer.xposed.core.devkit.DexSearchEngine

fun interface ClassLookup {
    fun find(cacheKey: String, query: DexSearchEngine.DexKitClassQuery): Class<*>?
}

object CustomEmojisFeature {
    @JvmStatic
    fun install(context: Context, classLoader: ClassLoader, prefs: SharedPreferences, lookup: ClassLookup) {}
}

object DeviceDefaultEmojisFeature {
    @JvmStatic
    fun install(context: Context, classLoader: ClassLoader, prefs: SharedPreferences, lookup: ClassLookup) {}
}

object NewChatFeature {
    @JvmStatic
    fun install(classLoader: ClassLoader, prefs: SharedPreferences): Boolean = false
}

object AudioToVoiceStatusFeature {
    @JvmStatic
    fun install(context: Context, classLoader: ClassLoader, prefs: SharedPreferences) {}
}

object StatusSplitterFeature {
    @JvmStatic
    fun install(context: Context, classLoader: ClassLoader, prefs: SharedPreferences) {}
}

/** Not shipped. Install is a no-op and the preference is forced off. */
object MessageBomberFeature {
    @JvmStatic
    fun install(context: Context, classLoader: ClassLoader, prefs: SharedPreferences) {}
}

/** Not shipped. */
object FileSizeSpooferFeature {
    @JvmStatic
    fun install(context: Context, classLoader: ClassLoader, prefs: SharedPreferences) {}
}

/** Not shipped. WhatsApp Plus is not unlocked. */
object UnlockWaPlusFeature {
    @JvmStatic
    fun install(context: Context, classLoader: ClassLoader, prefs: SharedPreferences) {}
}

/** Not shipped. Play Integrity is not bypassed. */
object PlayIntegrityBypassHook {
    @JvmStatic
    fun install(context: Context, classLoader: ClassLoader, prefs: SharedPreferences) {}
}
