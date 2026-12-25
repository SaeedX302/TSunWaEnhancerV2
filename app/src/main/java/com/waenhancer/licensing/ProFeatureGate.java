package com.waenhancer.licensing;

import android.content.Context;

/** Entitlements for hooks that are not part of this edition. */
public final class ProFeatureGate {
    private ProFeatureGate() {}

    public static final String AUDIO_TO_VOICE_STATUS = "audio_to_voice_status";
    public static final String AUDIO_TO_VOICE_STATUS_ENTITLEMENT = "audio_to_voice_status_entitlement";
    public static final String AUDIO_TO_VOICE_STATUS_PREF = "audio_to_voice_status";
    public static final String MESSAGE_BOMBER = "message_bomber";
    public static final String MESSAGE_BOMBER_ENTITLEMENT = "message_bomber_entitlement";
    public static final String MESSAGE_BOMBER_PREF = "message_bomber";
    public static final String STATUS_SPLITTER = "status_splitter";
    public static final String STATUS_SPLITTER_ENTITLEMENT = "status_splitter_entitlement";
    public static final String STATUS_SPLITTER_PREF = "status_splitter";
    public static final String FILE_SIZE_SPOOFER = "file_size_spoofer";
    public static final String FILE_SIZE_SPOOFER_ENTITLEMENT = "file_size_spoofer_entitlement";
    public static final String FILE_SIZE_SPOOFER_PREF = "file_size_spoofer";
    public static final String FILTER_ITEMS = "filter_items";
    public static final String FILTER_ITEMS_ENTITLEMENT = "filter_items_entitlement";
    public static final String UNLOCK_WA_PLUS = "unlock_wa_plus";
    public static final String UNLOCK_WA_PLUS_ENTITLEMENT = "unlock_wa_plus_entitlement";
    public static final String UNLOCK_WA_PLUS_PREF = "unlock_wa_plus";

    public static boolean isEntitled(Context context, String feature) {
        if (FILTER_ITEMS.equals(feature)) return true;
        return false;
    }
}
