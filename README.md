<div align="center">

<img src="app/src/main/res/drawable/ic_app_logo.webp" alt="TSun Enhancer app logo" width="128" />

# TSun Enhancer

**UI customization, automation, and privacy engine for WhatsApp on Android**

TSun Enhancer is Saeed's (TSun Studio) LSPosed module for WhatsApp and WhatsApp Business. Ink black-and-white UI, privacy tools, anti-delete, and customization. Based on the public WaEnhancer 2.1.0-beta-2 source, Apache 2.0.

[![Android Platform](https://img.shields.io/badge/Platform-Android%20API%2024%2B-3DDC84?style=flat&logo=android&logoColor=white)](https://developer.android.com)
[![Framework](https://img.shields.io/badge/Framework-LSPosed%20%7C%20Zygisk-orange?style=flat)](https://github.com/JingMatrix/LSPosed)
[![GitHub Downloads](https://img.shields.io/github/downloads/SaeedX302/TSunWaEnhancerV2/total.svg?label=GitHub%20Downloads&color=blue)](https://github.com/SaeedX302/TSunWaEnhancerV2/releases)
[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)
[![Development Status](https://img.shields.io/badge/Status-Active%20Development-success.svg)](https://github.com/SaeedX302/TSunWaEnhancerV2)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen.svg)](CONTRIBUTING.md)

**[Latest Release](https://github.com/SaeedX302/TSunWaEnhancerV2/releases/latest)** · **[TSun Studio](https://blog.tsunstudio.pw/)** · **[Documentation](docs/ARCHITECTURE.md)** · **[Report Bug](https://github.com/SaeedX302/TSunWaEnhancerV2/issues)**

</div>

---

## Star History

[![Star History Chart](https://api.star-history.com/chart?repos=waenhancerx/waenhancerx&type=date&legend=top-left)](https://www.star-history.com/?repos=waenhancerx%2Fwaenhancerx&type=date&legend=top-left)

---

## Contents

- [Star History](#star-history)
- [Why WaEnhancerX](#why-waenhancerx)
- [About V2 Architecture](#about-v2-architecture)
- [Key Features](#key-features)
- [Compatibility & Supported Clients](#compatibility--supported-clients)
- [Requirements](#requirements)
- [Installation Guide](#installation-guide)
- [Building from Source](#building-from-source)
- [Architecture & Design Principles](#architecture--design-principles)
- [Maintainer](#maintainer)
- [Community & Policies](#community--policies)
- [Important Notice & Disclaimer](#important-notice--disclaimer)
- [License](#license)

---

## Why TSun Enhancer

Most WhatsApp modifications require replacing your official application with suspicious, closed-source third-party repackaged APKs. These third-party APKs pose major account security risks, break safety attestation, and often bundle unwanted bloatware or trackers.

**TSun Enhancer keeps the native Xposed framework approach:**

- **Zero Client Tampering:** Works directly on top of the unmodified, genuine WhatsApp client from Google Play.
- **Deep System-Level Integration:** Injects settings natively into WhatsApp's internal preferences screen with full search engine support.
- **Dynamic CSS Theme Engine:** Style message bubbles, action bars, backgrounds, and UI layouts without decompiling or patching XML assets.
- **Local History and Exports:** Stores preserved-message history and media exports on the device. Network-dependent features and update checks have their own settings and behavior.

---

## About V2 Architecture

The public manager and hooks use Kotlin/Java, Jetpack Compose, Hilt and Android
framework APIs. Features live in `:app`. Private licensing, message bomber, Play
Integrity bypass, WhatsApp Plus unlock, and bootloader/keybox spoofing are not
part of this edition. The [architecture guide](docs/ARCHITECTURE.md)
maps the implemented components and their responsibilities.

The APK declares `minSdk 24` and `targetSdk 36`. These build settings do not imply
that every feature has been verified on every Android version or future host
release. Compatibility depends on the target APK, loaded hook framework and
individual hook behavior.

---

## Key Features

<div align="center">
<table>
<tr>
<td width="33%" valign="top">

### 🛡️ Privacy & Security
- **Anti-Delete Protection:** Prevent incoming messages from disappearing when sender deletes them.
- **View-Once Tools:** Controls for viewing and exporting view-once media on compatible host builds.
- **Self-Delete History:** Maintain local archives of messages you delete for yourself.
- **Receipt Control:** Granular control over blue ticks and delivered receipts.

</td>
<td width="33%" valign="top">

### 🎨 Customization & UI
- **CSS-like View Engine:** Fine-tune bubble colors, radiuses, and backgrounds with declarative rules.
- **Meta AI Cleanup:** Hide intrusive Meta AI icons, floating action buttons, and chat entries.
- **Material You (Monet):** Dynamic color theming aligned with system wallpaper palettes.

</td>
<td width="33%" valign="top">

### ⚡ System & Integration
- **Native Settings Injection:** Integrated right inside WhatsApp’s official settings hierarchy.
- **Built-in Search:** Instantly locate any tweak via native search bar indexing.
- **Safe Restart Policy:** Graceful, reliable WhatsApp process restart directly from the dashboard.
- **Tasker Integration:** Open a selected WhatsApp chat through the supported, user-confirmed automation flow.

</td>
</tr>
</table>
</div>

---

## Compatibility & Supported Clients

WAEX targets exact package names and evaluates configured version-name rules
before initializing its feature registry.

| Target package | Client | Scope of the declaration |
|---|---|---|
| `com.whatsapp` | WhatsApp Messenger | Declared target; version rules and feature-specific acceptance still apply. |
| `com.whatsapp.w4b` | WhatsApp Business | Declared target; version rules and feature-specific acceptance still apply. |
| Other explicitly listed packages | Alternative clients | Exact allowlist membership only; no authenticity or compatibility guarantee. |

See the [Client Compatibility Guide](docs/client-compatibility.md) for the actual
allowlist, built-in/custom rules, explicit bypass and unavailable-input states.
A matching rule or a green source test does not prove that every feature works.

---

## Requirements

1. A rooted Android device with a working Xposed-compatible framework such as
   LSPosed, configured for that device.
2. An installed target client listed in the module's scope and admitted by its
   configured version rules.
3. An Android version allowed by the APK's declared minimum SDK (currently API 24),
   plus framework and target-client compatibility. This is not a device test matrix.

The [manifest](app/src/main/AndroidManifest.xml) declares the Xposed metadata and
[arrays.xml](app/src/main/res/values/arrays.xml) declares the recommended scope.

---

## Installation Guide

1. **Download:** Install the Release APK from
   [GitHub Releases](https://github.com/SaeedX302/TSunWaEnhancerV2/releases) and read
   that release's notes.
2. **Install:** Install the APK on the Android device.
3. **Activate:** Enable TSun Enhancer in the loaded framework's manager.
4. **Set scope:** Enable **TSun Enhancer** (`com.tsunstudio.tsunenhancer`) and the installed
   target, such as `com.whatsapp` or `com.whatsapp.w4b`. System Framework (`android`)
   is not part of the declared scope in this source tree.
5. **Restart and inspect:** Restart the selected processes as required by the
   framework, open TSun Enhancer, and inspect its compatibility and injection
   diagnostics. Then check the configured entry point in the target app.

The current build configuration enables code minification and resource shrinking
for Release. Debug uses a different optimization configuration; it is still an APK
archive. A feature working in Debug must also be checked in optimized Release
before a release-specific issue is considered resolved.

---

## Building from Source

The repository currently declares SDK 36, JDK/toolchain 17, Android Gradle Plugin
9.0.1 and a Gradle distribution of 9.1.0 in the wrapper properties. Use an Android Studio version compatible with that
AGP release. The Kotlin catalog entry is 2.0.20; the resolved Gradle plugin/compiler
version also depends on AGP and should be recorded when validating a full build.

**This tree builds without the private licensing submodule.** That submodule is not
included, and its closed features are stubbed as no-ops. Configure an Android SDK
and a release keystore in `local.properties` (gitignored), then run:

```bash
./gradlew :app:assembleRelease
```

The configured output is
`app/build/outputs/apk/release/TSunEnhancer-v<VERSION_NAME>_release.apk`.
`VERSION_NAME` comes from [gradle.properties](gradle.properties).

Public-source checks can run without a signing key. See
[Development Setup and Tests](CONTRIBUTING.md#development-setup) for prerequisites,
commands and the distinction between source QA, local unit tests and device tests.

---

## Architecture & Design Principles

The manager uses `WaexPreferenceManager` and `PreferenceSchema`; injected features
read settings through `PreferenceBridgeClient` and `HookProvider`. `MainHook`
selects declared targets and invokes `VersionGuard` before `FeatureRegistry`
initializes the feature implementations.

- [Current architecture and source map](docs/ARCHITECTURE.md)
- [Client targeting and version-rule decisions](docs/client-compatibility.md)
- [Preference stores, backups and provider authorization](docs/preference-architecture.md)

These documents describe the public code. They distinguish implemented behavior
from historical design proposals and from checks requiring a full APK or device.

---

## Maintainer

**Saeed** ([SaeedX302](https://github.com/SaeedX302)) — TSun Studio.

This edition removes the private licensing module. Message bomber, Play Integrity bypass, WhatsApp Plus unlock, and bootloader/keybox spoofing are not included. Open WaEnhancer features (privacy, anti-delete, themes, media tools that live in this tree) stay.

Upstream copyright remains in [NOTICE](NOTICE) and [LICENSE](LICENSE), as the Apache License requires.

## Community & Policies

Join the community, contribute improvements, or review our standards:

- 💬 **TSun Studio:** [blog.tsunstudio.pw](https://blog.tsunstudio.pw/)
- 🤝 **Contributing:** [Contribution Guidelines](CONTRIBUTING.md)
- 📜 **Code of Conduct:** [Community Standards](CODE_OF_CONDUCT.md)
- 🔒 **Security:** [Security Policy & Disclosures](SECURITY.md)
- ♿ **Accessibility:** [Accessibility Statement](ACCESSIBILITY.md)

---

## Important Notice & Disclaimer

Please read this disclaimer carefully before using the software:

- **Educational & Research Purpose:** TSun Enhancer is a proof-of-concept project intended strictly for reverse-engineering research, Android UI/UX experimentation, and educational purposes.
- **No Affiliation:** This project is independent and is not affiliated with, authorized, sponsored, or endorsed by Meta Platforms, WhatsApp LLC, or any of their affiliates.
- **Use at Your Own Discretion:** Modifying client runtimes may violate third-party Terms of Service. The maintainers and contributors assume no liability for account bans, data loss, device instability, or any consequences resulting from the use of this tool.

---

## License

Apache License 2.0. See [LICENSE](LICENSE).

Copyright 2026 Saeed (TSun Studio) for TSun Enhancer modifications.
Copyright 2026 Mubashar Dev and the WaEnhancerX Organization for the WaEnhancer work this edition is built from.
