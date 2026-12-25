package com.waenhancer.licensing;

import android.content.Context;
import android.content.SharedPreferences;

/** Local edition gate. TSun Enhancer does not call the upstream license server. */
public final class LicenseManager {
    private LicenseManager() {}

    public interface LicenseCallback {
        void onSuccess(String planName, String expiresAtStr, String tgUsername);
        void onError(String message);
        default void onDeviceLimitReached(int linkedDevices, int deviceLimit) {}
        default void onLoginExpired() {}
    }

    public interface UnlinkCallback {
        void onSuccess();
        void onError(String msg);
    }

    public interface DevicesCallback {
        void onSuccess(int linked, int limit, String json);
        void onError(String msg);
    }

    public static String getProStatus(Context context) {
        return "ACTIVE";
    }

    public static String getProPlanName(Context context) {
        return "TSun";
    }

    public static SharedPreferences getSharedPreferences(Context context) {
        return context.getSharedPreferences("tsun_license", Context.MODE_PRIVATE);
    }

    public static boolean isValidLicensePattern(String key) {
        return false;
    }

    public static void silentCheck(Context context, Runnable after) {
        if (after != null) after.run();
    }

    public static void verifyLicense(Context context, String key, LicenseCallback callback) {
        if (callback != null) {
            callback.onError("TSun Enhancer does not use license keys. The included features are already enabled.");
        }
    }

    public static void activateWithSession(Context context, LicenseCallback callback) {
        if (callback != null) {
            callback.onError("Account activation is not used in TSun Enhancer.");
        }
    }

    public static void unlinkDevice(Context context, UnlinkCallback callback) {
        if (callback != null) callback.onSuccess();
    }

    public static void unlinkSpecificDevice(Context context, String deviceId, String devicePubKey, UnlinkCallback callback) {
        if (callback != null) callback.onSuccess();
    }

    public static void fetchConnectedDevices(Context context, DevicesCallback callback) {
        if (callback != null) callback.onSuccess(1, 1, "[]");
    }
}
