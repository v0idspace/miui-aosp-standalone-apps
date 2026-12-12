# ThemeManager Standalone AOSP Patch Guide (`v1.1.0`)

This documents all findings and changes made to `com.standalone.thememanager` (`v4.2.6.5`) so anyone can recreate the AOSP wallpaper picker + high-resolution Gallery download support.

## 1. Root Causes Discovered
1. **Broken MIUI Apply Dialog (`n5r1` / `WallpaperChooseDialog.kt`):**
   - Both wallpaper detail screens (`BaseWallpaperDetailFragment` / `m.smali` and `WallpaperSubjectActivity.smali`) open `WallpaperChooseDialog` (`n5r1`) → `WallpaperApplyTask` (`controller/n7h.smali` → `controller/zy.smali`) → `util/wx16.smali` (`MiuiWallpaperManager` IPC), which fails on AOSP with *"Couldn't apply to Lock screen"* or crashes.
2. **Missing `<queries>` Visibility (`AndroidManifest.xml`):**
   - With `targetSdkVersion="33"`, Android 11+ package visibility hides `com.android.wallpaper` (`ThemePicker.apk`) unless `<queries>` declares `android.service.wallpaper.CROP_AND_SET_WALLPAPER` and `ACTION_ATTACH_DATA`. Without it, `WallpaperManager.getCropAndSetWallpaperIntent(uri)` falls back to `Intent.createChooser(ACTION_ATTACH_DATA)` which shows **Contacts photo**.
3. **Stale Preview Image in AOSP `StandalonePreviewActivity`:**
   - Reusing a static cache filename (`aosp_wallpaper_temp.jpg`) causes `com.android.wallpaper.picker.StandalonePreviewActivity` to display its URI-cached thumbnail of the previous wallpaper while committing the newly written file bytes. Using a unique timestamped filename (`aosp_wallpaper_<timestamp>`) in `getCacheDir()` fixes this.
4. **CDN Compression & Resolution:**
   - Xiaomi Themes CDN preview URLs inject `webp/w{width}q{quality}/` (e.g. `webp/w1080q70/`) or `thumbnail/{webp,jpeg,png}/w{width}/`. Stripping those path segments fetches the original uncompressed image, with fallback to `w2160q100` and the original URL.

## 2. Modified Files & Hooks
- **`src/thememanager/java/com/android/thememanager/util/AospWallpaperHelper.java`** (compiled with `javac --release 11` + `d8 --min-api 26`, baksmalied into `smali_classes4/com/android/thememanager/util/`):
  - `applyWallpaper(Activity, onlineUrl, localPath, fallbackBitmap)`: resolves highest-res image, writes unique temp file in `cacheDir`, wraps with `androidx.core.content.FileProvider.g(ctx, "com.standalone.thememanager.fileprovider", file)`, and launches `CROP_AND_SET_WALLPAPER` / `com.android.wallpaper` directly.
  - `downloadWallpaper(Activity, onlineUrl, localPath, fallbackBitmap, title)`: saves highest-res image to `Pictures/Themes` via `MediaStore.Images.Media` (`IS_PENDING` on Android 10+).
- **`AndroidManifest.xml`**: Added `<queries>` for `com.android.wallpaper`, `CROP_AND_SET_WALLPAPER`, and `ACTION_ATTACH_DATA`.
- **Section 1 (`BaseWallpaperDetailFragment` — `smali/com/android/thememanager/activity/m.smali` & `res/layout/wallpaper_detail.xml`):**
  - `erbd()`: calls `AospWallpaperHelper.applyWallpaper(...)` instead of `n5r1`.
  - `@id/wallpaper_detail_scroll_btn` (`0x7f0b06f6`): set `VISIBLE` with `ic_aosp_download.xml`, wired in `onClick` to `AospWallpaperHelper.downloadWallpaper(...)`.
- **Section 2 (`WallpaperSubjectActivity` — `smali_classes2/com/android/thememanager/v9/WallpaperSubjectActivity.smali` & `res/layout/wallpaper_subject_title_message.xml`):**
  - `qkj8()`: calls `AospWallpaperHelper.applyWallpaper(this, uiProduct.originalImageUrl, null, null)`.
  - Added `@id/wallpaper_detail_scroll_btn` (`0x7f0b06f6`) next to `@id/apply`, wired in `i9jn()` and `onClick` to `AospWallpaperHelper.downloadWallpaper(...)`.
