package com.waenhancer.licensing.customprops;

/** Preference surface used by the custom AB props editor. Nullability matches SharedPreferences. */
public interface CustomAbPropsStore {
    boolean getBoolean(String key, boolean defaultValue);

    void putBoolean(String key, boolean value);

    String getString(String key, String defaultValue);

    void putString(String key, String value);
}
