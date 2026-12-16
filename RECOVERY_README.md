# Rocks Video Player — APK Source Recovery

## What this package contains
- Decompiled Java source recovered by JADX 1.5.7 from the supplied APK.
- Decoded Android resources, XML layouts, drawables, assets and manifest.
- Original package: `com.rocks.music.videoplayer`
- Version: `v12.1.486` (versionCode 1220)
- Manifest SDK values: min 24, target 36, compile 36
- Kotlin metadata indicates Kotlin 2.1.0 and Java 17 compatibility.

## Important limitations
This is a **decompiled recovery snapshot**, not the original source project.
The APK did not contain original Kotlin source, Gradle module files, dependency
declarations, signing configuration, build scripts, or source-control history.
JADX reported 35 decompilation errors and its progress log stopped at about 66%
of its class-processing count. Decompiled Java can contain invalid or approximate
control flow, missing names, and code that needs manual repair.

No premium, billing, subscription, or advertising logic has been changed in this
snapshot. Removing only billing libraries would be unsafe because unrelated
features and SDKs may depend on shared code. The premium gate implementation
still needs a reliable call-site trace and app-level testing.

## Project layout
`app/src/main/java` — recovered Java sources
`app/src/main/res` — decoded Android resources
`app/src/main/assets` — recovered assets
`app/src/main/AndroidManifest.xml` — decoded manifest

The Gradle files are only a starter scaffold. They are **not evidence that the
project currently builds**. Dependency versions and original module boundaries
must be reconstructed before a successful APK build can be claimed.

## Key recovery clues
- Product IDs found in `com.rocks.music.paid.PrePackConstant`:
  `premium_rocks_upgrade`, `rocks_player_ad_free_monthly`,
  `rocks_player_yearly_plan`.
- Premium-related source paths include:
  `com/rocks/music/paid/PrePackConstant.java`,
  `com/rocks/music/paid/BillingViewmodelListener.java`,
  `com/rocks/themelibrary/model/PremiumThresholdModal.java`,
  `com/rocks/themelibrary/paidDataClass/PremiumDataClass.java`,
  and premium UI binding classes under `com/rocks/music/videoplayer/databinding/`.
- These are investigation clues, not a complete list of gates.

## Recommended next recovery stage
Trace the app-owned premium checks and remote-config/threshold handling, identify
the feature entry points, then make a minimal source patch and test each feature.
Preserve the untouched APK as the baseline.
