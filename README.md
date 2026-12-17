# My Player

Video, music and photo app for Android, with no ads and no premium locks.

## Get the APK
Open **Actions** > **Build APK** > the latest green run, then download **MyPlayer-arm64** under Artifacts.
Unzip it and install. For older phones use **MyPlayer-universal**.

These builds are signed with a public debug key, for testing only.
Before publishing the app, create your own private signing key.

## Credits and licence
Based on [Next Player](https://github.com/anilbeesetti/nextplayer) by Anil Kumar Beesetti and contributors,
starting from commit 5197261. Changed in December 2026: new name and icon, new About screen links,
and an added music player and photo viewer (zoom by [Telephoto](https://github.com/saket/telephoto), Apache-2.0).

The 10-band equalizer (`app/src/main/java/com/alfawebdev/myplayer/eq`) comes from
[PixelPlayer OSS](https://github.com/PixelPlayerHQ/PixelPlayerOSS) by Theo Vilardo, GPL-3.0-or-later.

Licensed under the GNU GPL v3.0 (see `LICENSE`). If you share the app, you must share its source code
under the same licence.
