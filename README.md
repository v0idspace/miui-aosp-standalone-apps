# MIUI Apps Standalone AOSP Ports

Standalone, non-OS-dependent builds of MIUI **Themes** (for wallpapers & ringtones) and **Mi Wallpaper Carousel** ported to run on standard AOSP ROMs (Android 9–14+) and install **side-by-side** alongside stock MIUI system apps on Xiaomi/POCO devices.

## Included APKs

| App | APK | Package Name | Highlights |
| --- | --- | --- | --- |
| **Themes** | `ThemeManager-standalone.apk` | `com.standalone.thememanager` | Browse & download wallpapers and ringtones on AOSP; native AOSP ringtone & wallpaper apply support; installs side-by-side with stock `com.android.thememanager`. |
| **Mi Wallpaper Carousel** | `MiGalleryLockscreen-standalone.apk` | `com.standalone.carousel` | Self-launchable from launcher into Carousel settings; preserves original UI (`SysSettingActivity` & `Slideshow settings`); AOSP `WallpaperManager` (`FLAG_LOCK` / `FLAG_SYSTEM`) rotation on timed intervals or device unlock (`USER_PRESENT` / `SCREEN_OFF`); persistent `CarouselKeepAliveService` + optional *Unrestricted background usage* toggle; installs side-by-side with stock `com.mfashiongallery.emag`. |

## Installation

```bash
adb install ThemeManager-standalone.apk
adb install MiGalleryLockscreen-standalone.apk
```

Or download directly from the repository root / [Releases](../../releases).
