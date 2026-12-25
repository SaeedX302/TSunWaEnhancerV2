package com.waenhancer.licensing.features

import android.content.Context
import android.content.SharedPreferences

/**
 * Keybox and bootloader spoofing are not part of TSun Enhancer.
 * The screen can still open; nothing is fetched, stored, or injected.
 */
object BootloaderSpooferFeature {
    const val ENABLED = "tsun_bootloader_spoofer_enabled"
    const val CUSTOM_ENABLED = "tsun_bootloader_spoofer_custom"
    const val CUSTOM_XML = "tsun_bootloader_spoofer_custom_xml"
    const val DEFAULT_XML = "tsun_bootloader_spoofer_default_xml"

    data class CertInfo(
        val keyAlgorithm: String = "",
        val subject: String = "",
        val issuer: String = "",
        val serial: String = "",
        val notBefore: String = "",
        val notAfter: String = "",
        val sha256: String = ""
    )

    data class BootProbe(
        val deviceLocked: Boolean? = null,
        val verifiedBootState: Int? = null,
        val attested: Boolean = false,
        val securityLevel: Int? = null,
        val attestationVersion: Int? = null,
        val verifiedBootHash: String = "",
        val chain: List<CertInfo> = emptyList(),
        val isClean: Boolean = false
    )

    data class VerificationReport(
        val totalScore: Int = 0,
        val error: String = "",
        val source: String = "",
        val recommended: Boolean = false,
        val parsed: Boolean = false,
        val runtimeScore: Int = 0,
        val featureEnabled: Boolean = false,
        val hookActive: Boolean = false,
        val ecScore: Int = 0,
        val ecPresent: Boolean = false,
        val ecChainValid: Boolean = false,
        val ecKeyMatches: Boolean = false,
        val ecExpired: Boolean = false,
        val ecExpiry: String = "",
        val rsaNotInKeybox: Boolean = true,
        val rsaScore: Int = 0,
        val rsaPresent: Boolean = false,
        val rsaChainValid: Boolean = false,
        val rsaKeyMatches: Boolean = false,
        val rsaExpired: Boolean = false,
        val rsaExpiry: String = "",
        val integrityScore: Int = 0,
        val basicIntegrity: Boolean = false,
        val deviceIntegrity: Boolean = false,
        val strongIntegritySupported: Boolean = false
    )

    private const val REMOVED = "Keybox and bootloader spoofing are not included in TSun Enhancer."

    @JvmStatic fun install(context: Context, classLoader: ClassLoader, prefs: SharedPreferences) {}
    @JvmStatic fun getCustomKeyboxXml(context: Context): String = ""
    @JvmStatic fun getManagedKeyboxXml(context: Context): String = ""
    @JvmStatic fun getLastUpdated(context: Context): String = ""
    @JvmStatic fun getLastError(context: Context): String = REMOVED
    @JvmStatic fun syncDefaultKeybox(context: Context): String? = null
    @JvmStatic fun syncDefaultKeyboxAsync(context: Context) {}
    @JvmStatic fun syncDefaultKeyboxAsync(context: Context, done: (Boolean, String) -> Unit) {
        done(false, REMOVED)
    }
    @JvmStatic fun readDeviceBootState(context: Context): BootProbe = BootProbe()
    @JvmStatic fun verify(context: Context, xml: String, managed: Boolean): VerificationReport =
        VerificationReport(error = REMOVED)
    @JvmStatic fun parse(xml: String): Any {
        throw IllegalArgumentException(REMOVED)
    }
    @JvmStatic fun saveCustomKeyboxXml(context: Context, xml: String) {}
}
