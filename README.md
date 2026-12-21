# OryTune

OryTune is a music player for Android 8.0 and later. Listen in the background, follow lyrics as a song plays, and keep your library available offline.

**[Download APK](https://github.com/yooashuu/OryTune/releases/latest/download/OryTune.apk)**  ·  [Features](#features)

## Features

- **Playback** — Control your queue from the lock screen, adjust the equalizer and set a sleep timer.
- **Lyrics** — Follow time-synced lyrics when available.
- **Library** — Organize playlists, favorites, local tracks and downloads.
- **Personalization** — Choose a theme, change the player layout or match colors to album artwork.
- **Discovery** — Explore artists, albums, radio stations and podcasts.

## Installation

Download the universal APK on your Android device and open it to install. Future versions are available through the same download link. OryTune does not check for app updates in the background.

## Build for Android

Use JDK 21, Android SDK 37, NDK 27.2.12479018 and CMake 3.22.1. Open the repository root in Android Studio, or run the following from the root.

```sh
./gradlew :app:assembleDebug
```

On Windows use `gradlew.bat :app:assembleDebug`. The APK is in `app/build/outputs/apk/debug/`. The optional Telegram integration requires a separate TDLib build and is unavailable in this release.

## License

GPL-3.0. See LICENSE and THIRD_PARTY_NOTICES.md.
