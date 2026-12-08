# USMAN TV
Created by Usman. Free to use, with no USMAN TV subscription.

An all-in-one discovery and playback app, Android TV first and Android mobile second.
Catalog discovery (metadata) and playback are separate: USMAN TV only plays streams it is
legally authorized to play. It never bypasses subscriptions, DRM, logins or paywalls.

## Status
Phase 1 of 7: project architecture, Android TV shell (splash and home layout with sample
placeholder rows), CI debug APK build. No real catalog or playback yet.

## Build (no laptop needed)
Push to GitHub, open Actions > "CI (tests + debug APK)" > latest run > Artifacts > `usman-tv-debug-apk`. See docs/CI.md.

## Stack
Kotlin 2.0.21, Jetpack Compose + androidx.tv:tv-material 1.0.0, Compose BOM 2024.10.01,
Navigation Compose 2.8.4, AGP 8.7.3, Gradle 8.10.2, JDK 17, minSdk 23, targetSdk 35.
Planned: Media3 ExoPlayer, Retrofit/OkHttp, Room, DataStore.

## Configuration and secrets (see docs/SECRETS.md)
Nothing secret is committed.
