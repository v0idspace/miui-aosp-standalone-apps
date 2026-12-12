package com.android.thememanager.util;

import android.app.Activity;
import android.app.WallpaperManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class AospWallpaperHelper {
    private static final String FILE_PROVIDER_AUTHORITY = "com.standalone.thememanager.fileprovider";

    public static void applyWallpaper(final Activity activity, final String onlineUrl, final String localPath, final Bitmap fallbackBitmap) {
        if (activity == null) return;
        Toast.makeText(activity, "Preparing wallpaper...", Toast.LENGTH_SHORT).show();
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    byte[] data = resolveImageBytes(onlineUrl, localPath, fallbackBitmap);
                    if (data == null || data.length < 128) {
                        showToast(activity, "Failed to load wallpaper");
                        return;
                    }
                    String ext = detectExtension(data);
                    File cacheDir = activity.getCacheDir();
                    File[] oldFiles = cacheDir.listFiles();
                    if (oldFiles != null) {
                        for (int i = 0; i < oldFiles.length; i++) {
                            if (oldFiles[i].getName().startsWith("aosp_wallpaper_")) {
                                oldFiles[i].delete();
                            }
                        }
                    }
                    final File outFile = new File(cacheDir, "aosp_wallpaper_" + System.currentTimeMillis() + ext);
                    FileOutputStream fos = new FileOutputStream(outFile);
                    fos.write(data);
                    fos.flush();
                    fos.close();

                    final Uri contentUri = FileProvider.g(activity, FILE_PROVIDER_AUTHORITY, outFile);
                    final String mime = detectMime(data);
                    activity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            launchSystemWallpaperPicker(activity, contentUri, mime);
                        }
                    });
                } catch (Throwable t) {
                    showToast(activity, "Error: " + t.getMessage());
                }
            }
        }).start();
    }

    public static void downloadWallpaper(final Activity activity, final String onlineUrl, final String localPath, final Bitmap fallbackBitmap, final String title) {
        if (activity == null) return;
        Toast.makeText(activity, "Downloading wallpaper...", Toast.LENGTH_SHORT).show();
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    byte[] data = resolveImageBytes(onlineUrl, localPath, fallbackBitmap);
                    if (data == null || data.length < 128) {
                        showToast(activity, "Download failed");
                        return;
                    }
                    String ext = detectExtension(data);
                    String mime = detectMime(data);
                    String baseName = sanitizeName(title);
                    if (TextUtils.isEmpty(baseName)) {
                        baseName = "wallpaper_" + System.currentTimeMillis();
                    } else {
                        baseName = baseName + "_" + (System.currentTimeMillis() % 100000L);
                    }
                    String fileName = baseName + ext;

                    boolean saved = saveToGallery(activity, data, fileName, mime);
                    if (saved) {
                        showToast(activity, "Saved to Gallery (Pictures/Themes)");
                    } else {
                        showToast(activity, "Failed to save to Gallery");
                    }
                } catch (Throwable t) {
                    showToast(activity, "Download error: " + t.getMessage());
                }
            }
        }).start();
    }

    private static void launchSystemWallpaperPicker(Activity activity, Uri uri, String mime) {
        try {
            WallpaperManager wm = WallpaperManager.getInstance(activity);
            Intent intent = wm.getCropAndSetWallpaperIntent(uri);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            activity.startActivity(intent);
            return;
        } catch (Throwable ignored) {
        }
        try {
            Intent intent = new Intent("android.service.wallpaper.CROP_AND_SET_WALLPAPER");
            intent.setDataAndType(uri, mime);
            intent.putExtra("mimeType", mime);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            activity.startActivity(intent);
            return;
        } catch (Throwable ignored) {
        }
        try {
            Intent intent = new Intent(Intent.ACTION_ATTACH_DATA);
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setDataAndType(uri, mime);
            intent.putExtra("mimeType", mime);
            intent.setPackage("com.android.wallpaper");
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            activity.startActivity(intent);
            return;
        } catch (Throwable ignored) {
        }
        try {
            Intent intent = new Intent(Intent.ACTION_ATTACH_DATA);
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setDataAndType(uri, mime);
            intent.putExtra("mimeType", mime);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            activity.startActivity(Intent.createChooser(intent, "Set wallpaper"));
        } catch (Throwable t) {
            Toast.makeText(activity, "No wallpaper picker found", Toast.LENGTH_SHORT).show();
        }
    }

    private static boolean saveToGallery(Activity activity, byte[] data, String fileName, String mime) throws Exception {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentResolver resolver = activity.getContentResolver();
            ContentValues values = new ContentValues();
            values.put(MediaStore.MediaColumns.DISPLAY_NAME, fileName);
            values.put(MediaStore.MediaColumns.MIME_TYPE, mime);
            values.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/Themes");
            values.put(MediaStore.MediaColumns.IS_PENDING, 1);

            Uri itemUri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
            if (itemUri == null) return false;
            OutputStream os = resolver.openOutputStream(itemUri);
            if (os == null) return false;
            os.write(data);
            os.flush();
            os.close();

            values.clear();
            values.put(MediaStore.MediaColumns.IS_PENDING, 0);
            resolver.update(itemUri, values, null, null);
            return true;
        } else {
            File dir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Themes");
            if (!dir.exists()) dir.mkdirs();
            File out = new File(dir, fileName);
            FileOutputStream fos = new FileOutputStream(out);
            fos.write(data);
            fos.flush();
            fos.close();
            Intent scan = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, Uri.fromFile(out));
            activity.sendBroadcast(scan);
            return true;
        }
    }

    private static byte[] resolveImageBytes(String onlineUrl, String localPath, Bitmap fallbackBitmap) {
        if (!TextUtils.isEmpty(onlineUrl)) {
            List<String> candidates = buildCandidateUrls(onlineUrl);
            for (int i = 0; i < candidates.size(); i++) {
                byte[] downloaded = httpGetBytes(candidates.get(i));
                if (downloaded != null && downloaded.length > 1024 && isValidImageHeader(downloaded)) {
                    return downloaded;
                }
            }
        }
        if (!TextUtils.isEmpty(localPath)) {
            File f = new File(localPath);
            if (f.exists() && f.isFile() && f.length() > 1024) {
                byte[] fileBytes = readFileBytes(f);
                if (fileBytes != null && isValidImageHeader(fileBytes)) {
                    return fileBytes;
                }
            }
        }
        if (fallbackBitmap != null && !fallbackBitmap.isRecycled()) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            fallbackBitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
            return baos.toByteArray();
        }
        return null;
    }

    private static List<String> buildCandidateUrls(String url) {
        List<String> list = new ArrayList<String>();
        // 1. Strip Xiaomi CDN resize/compression path: webp/w1080q70/ or webp/w1080/ or thumbnail/webp/w1080/
        String raw = url.replaceFirst("webp/w\\d+(?:q\\d+)?/", "");
        raw = raw.replaceFirst("thumbnail/(?:webp|jpeg|png)/w\\d+/", "");
        if (!raw.equals(url)) {
            list.add(raw);
        }
        // 2. Try w2160 high-res fallback
        String hiRes = url.replaceFirst("webp/w\\d+q\\d+/", "webp/w2160q100/");
        if (hiRes.equals(url)) {
            hiRes = url.replaceFirst("w\\d+", "w2160");
        }
        if (!hiRes.equals(url) && !list.contains(hiRes)) {
            list.add(hiRes);
        }
        // 3. Original URL as last resort
        if (!list.contains(url)) {
            list.add(url);
        }
        return list;
    }

    private static byte[] httpGetBytes(String urlStr) {
        HttpURLConnection conn = null;
        try {
            URL url = new URL(urlStr);
            conn = (HttpURLConnection) url.openConnection();
            conn.setInstanceFollowRedirects(true);
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(20000);
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 15) AppleWebKit/537.36");
            int code = conn.getResponseCode();
            if (code >= 200 && code < 300) {
                InputStream is = conn.getInputStream();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                byte[] buf = new byte[16384];
                int len;
                while ((len = is.read(buf)) != -1) {
                    baos.write(buf, 0, len);
                }
                is.close();
                return baos.toByteArray();
            }
        } catch (Throwable ignored) {
        } finally {
            if (conn != null) conn.disconnect();
        }
        return null;
    }

    private static byte[] readFileBytes(File f) {
        try {
            FileInputStream fis = new FileInputStream(f);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buf = new byte[16384];
            int len;
            while ((len = fis.read(buf)) != -1) {
                baos.write(buf, 0, len);
            }
            fis.close();
            return baos.toByteArray();
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static boolean isValidImageHeader(byte[] d) {
        if (d.length < 12) return false;
        // JPEG
        if ((d[0] & 0xFF) == 0xFF && (d[1] & 0xFF) == 0xD8) return true;
        // PNG
        if ((d[0] & 0xFF) == 0x89 && d[1] == 'P' && d[2] == 'N' && d[3] == 'G') return true;
        // WEBP (RIFF....WEBP)
        if (d[0] == 'R' && d[1] == 'I' && d[2] == 'F' && d[3] == 'F' && d[8] == 'W' && d[9] == 'E' && d[10] == 'B' && d[11] == 'P') return true;
        return false;
    }

    private static String detectExtension(byte[] d) {
        if (d.length >= 4 && (d[0] & 0xFF) == 0x89 && d[1] == 'P') return ".png";
        if (d.length >= 12 && d[0] == 'R' && d[8] == 'W') return ".webp";
        return ".jpg";
    }

    private static String detectMime(byte[] d) {
        if (d.length >= 4 && (d[0] & 0xFF) == 0x89 && d[1] == 'P') return "image/png";
        if (d.length >= 12 && d[0] == 'R' && d[8] == 'W') return "image/webp";
        return "image/jpeg";
    }

    private static String sanitizeName(String s) {
        if (s == null) return "";
        String clean = s.replaceAll("[^a-zA-Z0-9._-]", "_");
        if (clean.length() > 40) clean = clean.substring(0, 40);
        return clean;
    }

    private static void showToast(final Activity activity, final String msg) {
        try {
            activity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show();
                }
            });
        } catch (Throwable ignored) {
        }
    }
}
